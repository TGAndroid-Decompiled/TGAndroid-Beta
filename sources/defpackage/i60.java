package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
public final class i60 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final o20 b;
    public final dig c;
    public d60 d;
    public final l60 e;
    public final boolean f;
    public final int g;
    public final h60 h;
    public final pb6 i = new pb6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public i60(AudioTrack audioTrack, o20 o20Var, dig digVar, xjb xjbVar) {
        int i;
        h60 h60Var;
        this.a = audioTrack;
        this.b = o20Var;
        this.c = digVar;
        int i2 = o20Var.a;
        boolean P = pjf.P(i2);
        this.f = P;
        if (P) {
            i = pjf.w(i2) * Integer.bitCount(o20Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new l60(new tm6(this, (byte) 6), xjbVar, audioTrack, o20Var.a, i, o20Var.f);
        if (Build.VERSION.SDK_INT >= 24 && digVar != null) {
            this.d = new d60(audioTrack, digVar);
        }
        if (c()) {
            h60Var = new h60(this);
        } else {
            h60Var = null;
        }
        this.h = h60Var;
    }

    public final long a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i60.a():long");
    }

    public final long b() {
        if (this.f) {
            long j = this.k;
            long j2 = this.g;
            String str = pjf.a;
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
            l60 l60Var = this.e;
            l60Var.A = true;
            l60Var.h.a.f = true;
        }
    }

    public final void f(sl8 sl8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = sl8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (!a.equals(logSessionId)) {
                this.a.setLogSessionId(a);
            }
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        dig digVar;
        k60 k60Var;
        o10 o10Var;
        boolean z;
        int i2;
        boolean z2;
        long j2 = j;
        o20 o20Var = this.b;
        boolean z3 = this.f;
        if (!z3 && this.p == 0) {
            this.p = db3.k(o20Var.a, byteBuffer);
        }
        pb6 pb6Var = this.i;
        pb6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = pb6Var.b;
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
                if (b > pjf.s(audioTrack.getSampleRate(), a())) {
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
                pb6Var.e(-1, new fz((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (o20Var.d) {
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
            if (z4 && (digVar = this.c) != null && (o10Var = (k60Var = (k60) digVar.a).h) != null) {
                l10 l10Var = l10.f;
                k60Var.g = l10Var;
                o10Var.p(l10Var);
            }
            throw new i20(write, z4);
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
