package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
public final class c70 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final i30 b;
    public final xv6 c;
    public x60 d;
    public final f70 e;
    public final boolean f;
    public final int g;
    public final b70 h;
    public final el6 i = new el6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public c70(AudioTrack audioTrack, i30 i30Var, xv6 xv6Var, y0c y0cVar) {
        int i;
        b70 b70Var;
        this.a = audioTrack;
        this.b = i30Var;
        this.c = xv6Var;
        int i2 = i30Var.a;
        boolean P = ghe.P(i2);
        this.f = P;
        if (P) {
            i = ghe.w(i2) * Integer.bitCount(i30Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new f70(new kb5(this), y0cVar, audioTrack, i30Var.a, i, i30Var.f);
        if (Build.VERSION.SDK_INT >= 24 && xv6Var != null) {
            this.d = new x60(audioTrack, xv6Var);
        }
        if (c()) {
            b70Var = new b70(this);
        } else {
            b70Var = null;
        }
        this.h = b70Var;
    }

    public final long a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c70.a():long");
    }

    public final long b() {
        if (this.f) {
            long j = this.k;
            long j2 = this.g;
            String str = ghe.a;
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
            f70 f70Var = this.e;
            f70Var.A = true;
            f70Var.h.a.f = true;
        }
    }

    public final void f(ex8 ex8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = ex8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (!a.equals(logSessionId)) {
                this.a.setLogSessionId(a);
            }
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        xv6 xv6Var;
        e70 e70Var;
        i20 i20Var;
        boolean z;
        int i2;
        boolean z2;
        long j2 = j;
        i30 i30Var = this.b;
        boolean z3 = this.f;
        if (!z3 && this.p == 0) {
            this.p = of3.k(i30Var.a, byteBuffer);
        }
        el6 el6Var = this.i;
        el6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = el6Var.b;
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
                if (b > ghe.s(audioTrack.getSampleRate(), a())) {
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
                el6Var.e(-1, new yz((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (i30Var.d) {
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
            if (z4 && (xv6Var = this.c) != null && (i20Var = (e70Var = (e70) xv6Var.a).h) != null) {
                f20 f20Var = f20.f;
                e70Var.g = f20Var;
                i20Var.p(f20Var);
            }
            throw new c30(write, z4);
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
