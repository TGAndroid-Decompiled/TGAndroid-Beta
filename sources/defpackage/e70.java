package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
public final class e70 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final k30 b;
    public final bw6 c;
    public z60 d;
    public final h70 e;
    public final boolean f;
    public final int g;
    public final d70 h;
    public final il6 i = new il6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public e70(AudioTrack audioTrack, k30 k30Var, bw6 bw6Var, yzb yzbVar) {
        int i;
        d70 d70Var;
        this.a = audioTrack;
        this.b = k30Var;
        this.c = bw6Var;
        int i2 = k30Var.a;
        boolean P = swc.P(i2);
        this.f = P;
        if (P) {
            i = swc.w(i2) * Integer.bitCount(k30Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new h70(new ob5(this), yzbVar, audioTrack, k30Var.a, i, k30Var.f);
        if (Build.VERSION.SDK_INT >= 24 && bw6Var != null) {
            this.d = new z60(audioTrack, bw6Var);
        }
        if (c()) {
            d70Var = new d70(this);
        } else {
            d70Var = null;
        }
        this.h = d70Var;
    }

    public final long a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e70.a():long");
    }

    public final long b() {
        if (this.f) {
            long j = this.k;
            long j2 = this.g;
            String str = swc.a;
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
            h70 h70Var = this.e;
            h70Var.A = true;
            h70Var.h.a.f = true;
        }
    }

    public final void f(jw8 jw8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = jw8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (!a.equals(logSessionId)) {
                this.a.setLogSessionId(a);
            }
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        bw6 bw6Var;
        g70 g70Var;
        k20 k20Var;
        boolean z;
        int i2;
        boolean z2;
        long j2 = j;
        k30 k30Var = this.b;
        boolean z3 = this.f;
        if (!z3 && this.p == 0) {
            this.p = uf3.k(k30Var.a, byteBuffer);
        }
        il6 il6Var = this.i;
        il6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = il6Var.b;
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
                if (b > swc.s(audioTrack.getSampleRate(), a())) {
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
                il6Var.e(-1, new a00((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (k30Var.d) {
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
            if (z4 && (bw6Var = this.c) != null && (k20Var = (g70Var = (g70) bw6Var.a).h) != null) {
                h20 h20Var = h20.f;
                g70Var.g = h20Var;
                k20Var.p(h20Var);
            }
            throw new e30(write, z4);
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
