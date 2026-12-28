package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
public final class jz implements re, we6, zje, ake, i55, mn0 {
    public final byte a;

    public jz(byte b) {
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
        ((a8) view).d(i, i);
    }

    @Override
    public final void d(laf lafVar) {
        cdg.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", lafVar);
    }

    @Override
    public final int e(wie wieVar, boolean z) {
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
                if (crh.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = aje.u0(aje.X5, wieVar);
                if (z) {
                    return aje.q1(0.9f, -15658735);
                }
                return ksg.n(f, u0, -14145496);
            case 14:
                crh.e(262144);
                return 0;
            case 15:
                if (crh.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return aje.q1(f2, aje.u0(aje.X5, wieVar));
            case 16:
                if (!crh.e(256)) {
                    return aje.v0(null, aje.A8, false);
                }
                int v0 = aje.v0(null, aje.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return aje.q1(f3, v0);
            case 17:
                if (crh.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return ksg.n(f4, aje.u0(aje.X5, wieVar), aje.u0(aje.De, wieVar));
            case 18:
                if (crh.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return ksg.n(f5, aje.u0(aje.X5, wieVar), aje.u0(aje.Il, wieVar));
            case 19:
                if (crh.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return ksg.n(f6, aje.u0(aje.X5, wieVar), aje.u0(aje.Il, wieVar));
            case 20:
                return 855638016;
            case 21:
                return 1073741824;
            case 22:
                return aje.q1(0.88f, aje.u0(aje.X5, wieVar));
            case 23:
                int u02 = aje.u0(aje.b5, wieVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return aje.q1(f7, u02);
            case 24:
                return aje.q1(0.075f, -16777216);
            case 25:
                if (crh.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return aje.q1(f8, aje.u0(aje.oj, wieVar));
            case 26:
                int u03 = aje.u0(aje.A8, wieVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return aje.q1(f9, u03);
            case 27:
                if (crh.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return ksg.n(f10, aje.u0(aje.X5, wieVar), aje.u0(aje.Hl, wieVar));
            case 28:
                if (crh.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return aje.q1(f11, aje.u0(aje.X5, wieVar));
            default:
                return aje.q1(0.78f, aje.u0(aje.b5, wieVar));
        }
    }

    @Override
    public final int f(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        x50 x50Var;
        switch (this.a) {
            case 4:
                pc3 pc3Var = (pc3) obj;
                rc3 rc3Var = pc3Var.a;
                if (pc3Var == rc3Var.j && rc3Var.n != null) {
                    ij2 ij2Var = rc3Var.p;
                    int i = ij2Var.b;
                    if (i != -1) {
                        long j2 = ((t20) ij2Var.e).f / i;
                        n60 n60Var = rc3Var.t;
                        n60Var.getClass();
                        j = t7f.e0(n60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    rc3Var.n.C0(t7f.n0(j), ((t20) rc3Var.p.e).f, SystemClock.elapsedRealtime() - rc3Var.Z);
                    return;
                }
                return;
            case 5:
                x50 x50Var2 = ((pc3) obj).a.n;
                if (x50Var2 != 0) {
                    x50Var2.e0(new Object());
                    return;
                }
                return;
            case 6:
                pc3 pc3Var2 = (pc3) obj;
                rc3 rc3Var2 = pc3Var2.a;
                if (pc3Var2 == rc3Var2.j && (x50Var = rc3Var2.n) != null && rc3Var2.R) {
                    x50Var.o0();
                    return;
                }
                return;
            case 7:
                pc3 pc3Var3 = (pc3) obj;
                rc3 rc3Var3 = pc3Var3.a;
                if (pc3Var3 == rc3Var3.j && rc3Var3.P) {
                    rc3Var3.Q = true;
                    return;
                }
                return;
            default:
                x50 x50Var3 = ((oc3) obj).a.n;
                if (x50Var3 != null) {
                    x50Var3.R();
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 1:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }
}
