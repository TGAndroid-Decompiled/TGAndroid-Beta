package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
public final class fz implements te, mb6, yve, zve, p25, gn0 {
    public final byte a;

    public fz(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final void b(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final void d(kmf kmfVar) {
        log.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", kmfVar);
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        switch (this.a) {
            case 13:
                if (a3i.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = ave.u0(ave.X5, wueVar);
                if (z) {
                    return ave.q1(0.9f, -15658735);
                }
                return u3h.n(f, u0, -14145496);
            case 14:
                a3i.e(262144);
                return 0;
            case 15:
                if (a3i.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return ave.q1(f2, ave.u0(ave.X5, wueVar));
            case 16:
                if (!a3i.e(256)) {
                    return ave.v0(null, ave.A8, false);
                }
                int v0 = ave.v0(null, ave.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return ave.q1(f3, v0);
            case 17:
                if (a3i.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return u3h.n(f4, ave.u0(ave.X5, wueVar), ave.u0(ave.De, wueVar));
            case 18:
                if (a3i.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return u3h.n(f5, ave.u0(ave.X5, wueVar), ave.u0(ave.Il, wueVar));
            case 19:
                if (a3i.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return u3h.n(f6, ave.u0(ave.X5, wueVar), ave.u0(ave.Il, wueVar));
            case 20:
                return 855638016;
            case 21:
                return 1073741824;
            case 22:
                return ave.q1(0.88f, ave.u0(ave.X5, wueVar));
            case 23:
                int u02 = ave.u0(ave.b5, wueVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return ave.q1(f7, u02);
            case 24:
                return ave.q1(0.075f, -16777216);
            case 25:
                if (a3i.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return ave.q1(f8, ave.u0(ave.oj, wueVar));
            case 26:
                int u03 = ave.u0(ave.A8, wueVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return ave.q1(f9, u03);
            case 27:
                if (a3i.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return u3h.n(f10, ave.u0(ave.X5, wueVar), ave.u0(ave.Hl, wueVar));
            case 28:
                if (a3i.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return ave.q1(f11, ave.u0(ave.X5, wueVar));
            default:
                return ave.q1(0.78f, ave.u0(ave.b5, wueVar));
        }
    }

    @Override
    public final int f(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        s50 s50Var;
        switch (this.a) {
            case 4:
                bb3 bb3Var = (bb3) obj;
                db3 db3Var = bb3Var.a;
                if (bb3Var == db3Var.j && db3Var.n != null) {
                    xh2 xh2Var = db3Var.p;
                    int i = xh2Var.b;
                    if (i != -1) {
                        long j2 = ((o20) xh2Var.e).f / i;
                        i60 i60Var = db3Var.t;
                        i60Var.getClass();
                        j = pjf.e0(i60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    db3Var.n.f2(pjf.n0(j), ((o20) db3Var.p.e).f, SystemClock.elapsedRealtime() - db3Var.Z);
                    return;
                }
                return;
            case 5:
                s50 s50Var2 = ((bb3) obj).a.n;
                if (s50Var2 != null) {
                    s50Var2.z1(new ojh((byte) 14));
                    return;
                }
                return;
            case 6:
                bb3 bb3Var2 = (bb3) obj;
                db3 db3Var2 = bb3Var2.a;
                if (bb3Var2 == db3Var2.j && (s50Var = db3Var2.n) != null && db3Var2.R) {
                    s50Var.V1();
                    return;
                }
                return;
            case 7:
                bb3 bb3Var3 = (bb3) obj;
                db3 db3Var3 = bb3Var3.a;
                if (bb3Var3 == db3Var3.j && db3Var3.P) {
                    db3Var3.Q = true;
                    return;
                }
                return;
            default:
                s50 s50Var3 = ((ab3) obj).a.n;
                if (s50Var3 != null) {
                    s50Var3.H0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 1:
                bfVar.dismiss();
                return;
            default:
                bfVar.dismiss();
                return;
        }
    }
}
