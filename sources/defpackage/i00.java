package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class i00 implements fb6, ed, utb, vtb, yl0, hu7 {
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
                        j = ghc.Z(u40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    pb3Var.n.A0(ghc.i0(j), ((c10) pb3Var.p.e).f, SystemClock.elapsedRealtime() - pb3Var.Z);
                    return;
                }
                return;
            case 3:
                e40 e40Var2 = ((nb3) obj).a.n;
                if (e40Var2 != null) {
                    e40Var2.t(new pi5((byte) 14));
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
    public final int l(vsb vsbVar, boolean z) {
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
                int v0 = zsb.v0(zsb.d6, vsbVar);
                if (z) {
                    return zsb.p1(0.9f, -15658735);
                }
                return ezd.m(f, v0, -14145496);
            case 11:
                if (mb6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return zsb.p1(f2, zsb.v0(zsb.d6, vsbVar));
            case 12:
                if (!mb6.e(256)) {
                    return zsb.w0(null, zsb.G8, false);
                }
                int w0 = zsb.w0(null, zsb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return zsb.p1(f3, w0);
            case 13:
                if (mb6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return ezd.m(f4, zsb.v0(zsb.d6, vsbVar), zsb.v0(zsb.Je, vsbVar));
            case 14:
                if (mb6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return ezd.m(f5, zsb.v0(zsb.a7, vsbVar), zsb.v0(zsb.d6, vsbVar));
            case 15:
                if (mb6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return ezd.m(f6, zsb.v0(zsb.d6, vsbVar), zsb.v0(zsb.Ql, vsbVar));
            case 16:
                if (mb6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return ezd.m(f7, zsb.v0(zsb.d6, vsbVar), zsb.v0(zsb.Ql, vsbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return zsb.p1(0.88f, zsb.v0(zsb.d6, vsbVar));
            case 20:
                if (mb6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return zsb.p1(f8, zsb.v0(zsb.wj, vsbVar));
            case 21:
                int v02 = zsb.v0(zsb.h5, vsbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return zsb.p1(f9, v02);
            case 22:
                return zsb.p1(0.075f, -16777216);
            case 23:
                int v03 = zsb.v0(zsb.G8, vsbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return zsb.p1(f10, v03);
            case 24:
                if (mb6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return ezd.m(f11, zsb.v0(zsb.d6, vsbVar), zsb.v0(zsb.Pl, vsbVar));
            case 25:
                if (mb6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return zsb.p1(f12, zsb.v0(zsb.d6, vsbVar));
            case 26:
                return zsb.p1(0.78f, zsb.v0(zsb.h5, vsbVar));
            case 27:
                return zsb.p1(0.7f, zsb.v0(zsb.d6, vsbVar));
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
