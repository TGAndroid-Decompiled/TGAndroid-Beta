package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
public final class e60 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final j20 b;
    public final uu6 c;
    public z50 d;
    public final h60 e;
    public final boolean f;
    public final int g;
    public final d60 h;
    public final bk6 i = new bk6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public e60(AudioTrack audioTrack, j20 j20Var, uu6 uu6Var, dzb dzbVar) {
        int i;
        d60 d60Var;
        this.a = audioTrack;
        this.b = j20Var;
        this.c = uu6Var;
        int i2 = j20Var.a;
        boolean P = ovc.P(i2);
        this.f = P;
        if (P) {
            i = ovc.w(i2) * Integer.bitCount(j20Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new h60(new ha5(this), dzbVar, audioTrack, j20Var.a, i, j20Var.f);
        if (Build.VERSION.SDK_INT >= 24 && uu6Var != null) {
            this.d = new z50(audioTrack, uu6Var);
        }
        if (c()) {
            d60Var = new d60(this);
        } else {
            d60Var = null;
        }
        this.h = d60Var;
    }

    public final long a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e60.a():long");
    }

    public final long b() {
        if (this.f) {
            long j = this.k;
            long j2 = this.g;
            String str = ovc.a;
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
            h60 h60Var = this.e;
            h60Var.A = true;
            h60Var.h.a.f = true;
        }
    }

    public final void f(wv8 wv8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = wv8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (!a.equals(logSessionId)) {
                this.a.setLogSessionId(a);
            }
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        uu6 uu6Var;
        g60 g60Var;
        k10 k10Var;
        boolean z;
        int i2;
        boolean z2;
        long j2 = j;
        j20 j20Var = this.b;
        boolean z3 = this.f;
        if (!z3 && this.p == 0) {
            this.p = te3.k(j20Var.a, byteBuffer);
        }
        bk6 bk6Var = this.i;
        bk6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = bk6Var.b;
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
                if (b > ovc.s(audioTrack.getSampleRate(), a())) {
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
                bk6Var.e(-1, new xz((byte) 3));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (j20Var.d) {
            if (j2 == Long.MIN_VALUE) {
                j2 = this.m;
            } else {
                this.m = j2;
            }
            int remaining2 = byteBuffer.remaining();
            if (Build.VERSION.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining2, 1, j2 * 1000);
            } else {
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
                    int write2 = audioTrack.write(this.n, remaining3, 1);
                    if (write2 < 0) {
                        this.o = 0;
                        write = write2;
                    } else if (write2 < remaining3) {
                        write = 0;
                    }
                }
                write = audioTrack.write(byteBuffer, remaining2, 1);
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
            if (z4 && (uu6Var = this.c) != null && (k10Var = (g60Var = (g60) uu6Var.a).h) != null) {
                h10 h10Var = h10.f;
                g60Var.g = h10Var;
                k10Var.n(h10Var);
            }
            throw new d20(write, z4);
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
