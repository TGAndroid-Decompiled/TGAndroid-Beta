package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
public final class k40 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final r00 b;
    public final al6 c;
    public f40 d;
    public final n40 e;
    public final boolean f;
    public final int g;
    public final j40 h;
    public final ka6 i = new ka6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public k40(AudioTrack audioTrack, r00 r00Var, al6 al6Var, skb skbVar) {
        int i;
        j40 j40Var;
        this.a = audioTrack;
        this.b = r00Var;
        this.c = al6Var;
        int i2 = r00Var.a;
        boolean N = egc.N(i2);
        this.f = N;
        if (N) {
            i = egc.u(i2) * Integer.bitCount(r00Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new n40(new o15(this), skbVar, audioTrack, r00Var.a, i, r00Var.f);
        if (Build.VERSION.SDK_INT >= 24 && al6Var != null) {
            this.d = new f40(audioTrack, al6Var);
        }
        if (c()) {
            j40Var = new j40(this);
        } else {
            j40Var = null;
        }
        this.h = j40Var;
    }

    public final long a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.a():long");
    }

    public final long b() {
        if (this.f) {
            long j = this.k;
            long j2 = this.g;
            String str = egc.a;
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
            n40 n40Var = this.e;
            n40Var.A = true;
            n40Var.h.a.f = true;
        }
    }

    public final void f(sj8 sj8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = sj8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (!a.equals(logSessionId)) {
                this.a.setLogSessionId(a);
            }
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        al6 al6Var;
        m40 m40Var;
        uz uzVar;
        boolean z;
        int i2;
        boolean z2;
        long j2 = j;
        r00 r00Var = this.b;
        boolean z3 = this.f;
        if (!z3 && this.p == 0) {
            this.p = va3.k(r00Var.a, byteBuffer);
        }
        ka6 ka6Var = this.i;
        ka6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = ka6Var.a;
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
                if (b > egc.b0(a(), audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
                ka6Var.e(-1, new wz((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (r00Var.d) {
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
            if (z4 && (al6Var = this.c) != null && (uzVar = (m40Var = (m40) al6Var.b).h) != null) {
                rz rzVar = rz.f;
                m40Var.g = rzVar;
                uzVar.k(rzVar);
            }
            throw new l00(write, z4);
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
