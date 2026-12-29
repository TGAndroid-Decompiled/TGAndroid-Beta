package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
public final class jz implements re, af6, xme, yme, j55, mn0 {
    public final byte a;

    public jz(byte b) {
        this.a = b;
    }

    public static AudioDescriptor c(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static void f(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override
    public final int b(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void d(hef hefVar) {
        tgg.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", hefVar);
    }

    @Override
    public final int e(ule uleVar, boolean z) {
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
                if (tuh.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = yle.u0(yle.X5, uleVar);
                if (z) {
                    return yle.q1(0.9f, -15658735);
                }
                return awg.n(f, u0, -14145496);
            case 14:
                tuh.e(262144);
                return 0;
            case 15:
                if (tuh.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return yle.q1(f2, yle.u0(yle.X5, uleVar));
            case 16:
                if (!tuh.e(256)) {
                    return yle.v0(null, yle.A8, false);
                }
                int v0 = yle.v0(null, yle.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return yle.q1(f3, v0);
            case 17:
                if (tuh.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return awg.n(f4, yle.u0(yle.X5, uleVar), yle.u0(yle.De, uleVar));
            case 18:
                if (tuh.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return awg.n(f5, yle.u0(yle.X5, uleVar), yle.u0(yle.Il, uleVar));
            case 19:
                if (tuh.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return awg.n(f6, yle.u0(yle.X5, uleVar), yle.u0(yle.Il, uleVar));
            case 20:
                return 855638016;
            case 21:
                return 1073741824;
            case 22:
                return yle.q1(0.88f, yle.u0(yle.X5, uleVar));
            case 23:
                int u02 = yle.u0(yle.b5, uleVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return yle.q1(f7, u02);
            case 24:
                return yle.q1(0.075f, -16777216);
            case 25:
                if (tuh.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return yle.q1(f8, yle.u0(yle.oj, uleVar));
            case 26:
                int u03 = yle.u0(yle.A8, uleVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return yle.q1(f9, u03);
            case 27:
                if (tuh.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return awg.n(f10, yle.u0(yle.X5, uleVar), yle.u0(yle.Hl, uleVar));
            case 28:
                if (tuh.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return yle.q1(f11, yle.u0(yle.X5, uleVar));
            default:
                return yle.q1(0.78f, yle.u0(yle.b5, uleVar));
        }
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        x50 x50Var;
        switch (this.a) {
            case 4:
                qc3 qc3Var = (qc3) obj;
                sc3 sc3Var = qc3Var.a;
                if (qc3Var == sc3Var.j && sc3Var.n != null) {
                    jj2 jj2Var = sc3Var.p;
                    int i = jj2Var.b;
                    if (i != -1) {
                        long j2 = ((t20) jj2Var.e).f / i;
                        n60 n60Var = sc3Var.t;
                        n60Var.getClass();
                        j = lbf.e0(n60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    sc3Var.n.A0(lbf.n0(j), ((t20) sc3Var.p.e).f, SystemClock.elapsedRealtime() - sc3Var.Z);
                    return;
                }
                return;
            case 5:
                x50 x50Var2 = ((qc3) obj).a.n;
                if (x50Var2 != 0) {
                    x50Var2.e0(new Object());
                    return;
                }
                return;
            case 6:
                qc3 qc3Var2 = (qc3) obj;
                sc3 sc3Var2 = qc3Var2.a;
                if (qc3Var2 == sc3Var2.j && (x50Var = sc3Var2.n) != null && sc3Var2.R) {
                    x50Var.o0();
                    return;
                }
                return;
            case 7:
                qc3 qc3Var3 = (qc3) obj;
                sc3 sc3Var3 = qc3Var3.a;
                if (qc3Var3 == sc3Var3.j && sc3Var3.P) {
                    sc3Var3.Q = true;
                    return;
                }
                return;
            default:
                x50 x50Var3 = ((pc3) obj).a.n;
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
