package defpackage;

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;
public final class g30 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public g30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        oec oecVar;
        switch (this.a) {
            case 0:
                r30 r30Var = (r30) this.d;
                long j = this.b;
                long j2 = this.c;
                if (r30Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    r30Var.p = j3;
                    r30Var.r = 0L;
                    r30Var.s = r30.r(j3);
                    r30Var.i();
                    return;
                }
                return;
            case 1:
                long j4 = this.b;
                long j5 = this.c;
                r30 r30Var2 = (r30) ((w20) this.d).c;
                if (j4 == r30Var2.o) {
                    r30Var2.n = null;
                    r30Var2.p += j5;
                    r30Var2.q = 0L;
                    r30Var2.i.removeCallbacks(r30Var2.D);
                    int i = r30Var2.G;
                    if (i == 10) {
                        r30Var2.c();
                        r30Var2.t();
                        r30Var2.l("cancelled");
                        return;
                    } else if (i == 9) {
                        r30Var2.c();
                        r30Var2.t();
                        return;
                    } else if (r30Var2.v) {
                        r30Var2.v = false;
                        r30Var2.i();
                        return;
                    } else if (i == 4) {
                        p30 p30Var = r30Var2.z;
                        if (p30Var == null) {
                            r30Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j6 = r30Var2.j();
                        r30Var2.r = 0L;
                        r30Var2.s = j6;
                        r30Var2.j.execute(new c(r30Var2, p30Var, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((ha2) this.d).i0(this.b, this.c);
                return;
            case 3:
                long j7 = this.b;
                ((io3) this.d).l(j7, Math.max(120L, this.c - j7));
                return;
            case 4:
                fg7 fg7Var = (fg7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                gl6 gl6Var = fg7Var.J1;
                HashMap hashMap = fg7Var.L1;
                if (j8 != 0) {
                    String str = j9 + "_" + j8;
                    yf7 yf7Var = (yf7) hashMap.get(str);
                    if (yf7Var != null) {
                        fg7Var.P(yf7Var);
                        fg7Var.K1.remove(yf7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                yf7 yf7Var2 = (yf7) gl6Var.f(j9);
                if (yf7Var2 != null) {
                    fg7Var.P(yf7Var2);
                    fg7Var.I1.remove(yf7Var2);
                    gl6Var.l(j9);
                    return;
                }
                return;
            default:
                a3d a3dVar = (a3d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                a3dVar.h = j10;
                a3dVar.n = j11;
                va vaVar = a3dVar.a;
                if (vaVar != null && (oecVar = vaVar.g3) != null && vaVar.H) {
                    oecVar.O(true);
                    return;
                }
                return;
        }
    }
}
