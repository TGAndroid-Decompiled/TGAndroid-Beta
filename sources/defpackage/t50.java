package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
public final class t50 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final z10 b;
    public final yi9 c;
    public o50 d;
    public final w50 e;
    public final boolean f;
    public final int g;
    public final s50 h;
    public final ve6 i = new ve6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public t50(AudioTrack audioTrack, z10 z10Var, yi9 yi9Var, arb arbVar) {
        int i;
        s50 s50Var;
        this.a = audioTrack;
        this.b = z10Var;
        this.c = yi9Var;
        int i2 = z10Var.a;
        boolean N = pmc.N(i2);
        this.f = N;
        if (N) {
            i = pmc.u(i2) * Integer.bitCount(z10Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new w50(new pv2(this), arbVar, audioTrack, z10Var.a, i, z10Var.f);
        if (Build.VERSION.SDK_INT >= 24 && yi9Var != null) {
            this.d = new o50(audioTrack, yi9Var);
        }
        if (c()) {
            s50Var = new s50(this);
        } else {
            s50Var = null;
        }
        this.h = s50Var;
    }

    public final long a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t50.a():long");
    }

    public final long b() {
        if (this.f) {
            long j = this.k;
            long j2 = this.g;
            String str = pmc.a;
            return ((j + j2) - 1) / j2;
        }
        return this.l;
    }

    public final boolean c() {
        if (Build.VERSION.SDK_INT >= 29 && this.a.isOffloadedPlayback()) {
            return true;
        }
        return false;
    }

    public final void d(int i, int i2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.a.setOffloadDelayPadding(i, i2);
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 29) {
            AudioTrack audioTrack = this.a;
            if (audioTrack.getPlayState() != 3) {
                return;
            }
            audioTrack.setOffloadEndOfStream();
            w50 w50Var = this.e;
            w50Var.A = true;
            w50Var.h.a.f = true;
        }
    }

    public final void f(dp8 dp8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = dp8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (!a.equals(logSessionId)) {
                this.a.setLogSessionId(a);
            }
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        yi9 yi9Var;
        v50 v50Var;
        e10 e10Var;
        boolean z;
        int i2;
        boolean z2;
        long j2 = j;
        z10 z10Var = this.b;
        boolean z3 = this.f;
        if (!z3 && this.p == 0) {
            this.p = ed3.k(z10Var.a, byteBuffer);
        }
        ve6 ve6Var = this.i;
        ve6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = ve6Var.a;
        AudioTrack audioTrack2 = this.a;
        boolean z4 = false;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z5 = this.r;
                audioTrack = audioTrack2;
                if (b > pmc.b0(a(), audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP)) {
                    z = true;
                } else {
                    z = false;
                }
                this.r = z;
                if (z5 && !z && audioTrack.getPlayState() != 1) {
                    i2 = this.q + 1;
                } else {
                    i2 = this.q;
                }
            }
            if (i2 > this.q) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.q = i2;
            if (z2) {
                ve6Var.e(-1, new g10((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (z10Var.d) {
            if (j2 == Long.MIN_VALUE) {
                j2 = this.m;
            } else {
                this.m = j2;
            }
            int remaining2 = byteBuffer.remaining();
            if (Build.VERSION.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining2, 1, j2 * 1000);
            } else {
                AudioTrack audioTrack3 = audioTrack;
                if (this.n == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.n = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.n.putInt(1431633921);
                }
                if (this.o == 0) {
                    this.n.putInt(4, remaining2);
                    this.n.putLong(8, j2 * 1000);
                    this.n.position(0);
                    this.o = remaining2;
                }
                int remaining3 = this.n.remaining();
                if (remaining3 > 0) {
                    int write2 = audioTrack3.write(this.n, remaining3, 1);
                    if (write2 < 0) {
                        this.o = 0;
                        write = write2;
                    } else if (write2 < remaining3) {
                        write = 0;
                    }
                }
                write = audioTrack3.write(byteBuffer, remaining2, 1);
                if (write < 0) {
                    this.o = 0;
                } else {
                    this.o -= write;
                }
            }
        } else {
            write = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (write < 0) {
            if ((Build.VERSION.SDK_INT >= 24 && write == -6) || write == -32) {
                z4 = true;
            }
            if (z4 && (yi9Var = this.c) != null && (e10Var = (v50Var = (v50) yi9Var.a).h) != null) {
                b10 b10Var = b10.f;
                v50Var.g = b10Var;
                e10Var.n(b10Var);
            }
            throw new t10(write, z4);
        }
        if (write == remaining) {
            z4 = true;
        }
        if (z3) {
            this.k += write;
            return z4;
        }
        if (z4) {
            this.l = (this.p * i) + this.l;
        }
        return z4;
    }
}
