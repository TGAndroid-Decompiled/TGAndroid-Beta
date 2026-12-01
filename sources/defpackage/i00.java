package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class i00 implements fb6, ed, xtb, ytb, yl0, ku7 {
    public final byte a;

    public i00(byte b) {
        this.a = b;
    }

    public static AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        e40 e40Var;
        switch (this.a) {
            case 2:
                nb3 nb3Var = (nb3) obj;
                pb3 pb3Var = nb3Var.a;
                if (nb3Var == pb3Var.j && pb3Var.n != null) {
                    qi2 qi2Var = pb3Var.p;
                    int i = qi2Var.b;
                    if (i != -1) {
                        long j2 = ((c10) qi2Var.e).f / i;
                        u40 u40Var = pb3Var.t;
                        u40Var.getClass();
                        j = jhc.Z(u40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    pb3Var.n.A0(jhc.i0(j), ((c10) pb3Var.p.e).f, SystemClock.elapsedRealtime() - pb3Var.Z);
                    return;
                }
                return;
            case 3:
                e40 e40Var2 = ((nb3) obj).a.n;
                if (e40Var2 != null) {
                    e40Var2.t(new qi5((byte) 14));
                    return;
                }
                return;
            case 4:
                nb3 nb3Var2 = (nb3) obj;
                pb3 pb3Var2 = nb3Var2.a;
                if (nb3Var2 == pb3Var2.j && (e40Var = pb3Var2.n) != null && pb3Var2.R) {
                    e40Var.v0();
                    return;
                }
                return;
            case 5:
                nb3 nb3Var3 = (nb3) obj;
                pb3 pb3Var3 = nb3Var3.a;
                if (nb3Var3 == pb3Var3.j && pb3Var3.P) {
                    pb3Var3.Q = true;
                    return;
                }
                return;
            default:
                e40 e40Var3 = ((mb3) obj).a.n;
                if (e40Var3 != null) {
                    e40Var3.W();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(ysb ysbVar, boolean z) {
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
        float f12;
        switch (this.a) {
            case 10:
                if (mb6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = ctb.v0(ctb.d6, ysbVar);
                if (z) {
                    return ctb.p1(0.9f, -15658735);
                }
                return hzd.m(f, v0, -14145496);
            case 11:
                if (mb6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return ctb.p1(f2, ctb.v0(ctb.d6, ysbVar));
            case 12:
                if (!mb6.e(256)) {
                    return ctb.w0(null, ctb.G8, false);
                }
                int w0 = ctb.w0(null, ctb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return ctb.p1(f3, w0);
            case 13:
                if (mb6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return hzd.m(f4, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Je, ysbVar));
            case 14:
                if (mb6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return hzd.m(f5, ctb.v0(ctb.a7, ysbVar), ctb.v0(ctb.d6, ysbVar));
            case 15:
                if (mb6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return hzd.m(f6, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Ql, ysbVar));
            case 16:
                if (mb6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return hzd.m(f7, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Ql, ysbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return ctb.p1(0.88f, ctb.v0(ctb.d6, ysbVar));
            case 20:
                if (mb6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return ctb.p1(f8, ctb.v0(ctb.wj, ysbVar));
            case 21:
                int v02 = ctb.v0(ctb.h5, ysbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return ctb.p1(f9, v02);
            case 22:
                return ctb.p1(0.075f, -16777216);
            case 23:
                int v03 = ctb.v0(ctb.G8, ysbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return ctb.p1(f10, v03);
            case 24:
                if (mb6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return hzd.m(f11, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Pl, ysbVar));
            case 25:
                if (mb6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return ctb.p1(f12, ctb.v0(ctb.d6, ysbVar));
            case 26:
                return ctb.p1(0.78f, ctb.v0(ctb.h5, ysbVar));
            case 27:
                return ctb.p1(0.7f, ctb.v0(ctb.d6, ysbVar));
            default:
                mb6.e(262144);
                return 0;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }
}
