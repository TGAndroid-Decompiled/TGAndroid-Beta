package defpackage;

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;
public final class u30 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public u30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        lfc lfcVar;
        switch (this.a) {
            case 0:
                f40 f40Var = (f40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (f40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    f40Var.p = j3;
                    f40Var.r = 0L;
                    f40Var.s = f40.r(j3);
                    f40Var.i();
                    return;
                }
                return;
            case 1:
                long j4 = this.b;
                long j5 = this.c;
                f40 f40Var2 = (f40) ((k30) this.d).c;
                if (j4 == f40Var2.o) {
                    f40Var2.n = null;
                    f40Var2.p += j5;
                    f40Var2.q = 0L;
                    f40Var2.i.removeCallbacks(f40Var2.D);
                    int i = f40Var2.G;
                    if (i == 10) {
                        f40Var2.c();
                        f40Var2.t();
                        f40Var2.l("cancelled");
                        return;
                    } else if (i == 9) {
                        f40Var2.c();
                        f40Var2.t();
                        return;
                    } else if (f40Var2.v) {
                        f40Var2.v = false;
                        f40Var2.i();
                        return;
                    } else if (i == 4) {
                        d40 d40Var = f40Var2.z;
                        if (d40Var == null) {
                            f40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j6 = f40Var2.j();
                        f40Var2.r = 0L;
                        f40Var2.s = j6;
                        f40Var2.j.execute(new c(f40Var2, d40Var, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((va2) this.d).j0(this.b, this.c);
                return;
            case 3:
                long j7 = this.b;
                ((dp3) this.d).l(j7, Math.max(120L, this.c - j7));
                return;
            case 4:
                ah7 ah7Var = (ah7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                bm6 bm6Var = ah7Var.L1;
                HashMap hashMap = ah7Var.N1;
                if (j8 != 0) {
                    String str = j9 + "_" + j8;
                    tg7 tg7Var = (tg7) hashMap.get(str);
                    if (tg7Var != null) {
                        ah7Var.P(tg7Var);
                        ah7Var.M1.remove(tg7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                tg7 tg7Var2 = (tg7) bm6Var.f(j9);
                if (tg7Var2 != null) {
                    ah7Var.P(tg7Var2);
                    ah7Var.K1.remove(tg7Var2);
                    bm6Var.l(j9);
                    return;
                }
                return;
            default:
                a4d a4dVar = (a4d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                a4dVar.h = j10;
                a4dVar.n = j11;
                wa waVar = a4dVar.a;
                if (waVar != null && (lfcVar = waVar.g3) != null && waVar.H) {
                    lfcVar.O(true);
                    return;
                }
                return;
        }
    }
}
