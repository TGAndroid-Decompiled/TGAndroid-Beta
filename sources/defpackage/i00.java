package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class i00 implements fb6, ed, ztb, aub, yl0, lu7 {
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
                        j = mhc.Z(u40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    pb3Var.n.A0(mhc.i0(j), ((c10) pb3Var.p.e).f, SystemClock.elapsedRealtime() - pb3Var.Z);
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
    public final int m(atb atbVar, boolean z) {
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
                int v0 = etb.v0(etb.d6, atbVar);
                if (z) {
                    return etb.p1(0.9f, -15658735);
                }
                return izd.m(f, v0, -14145496);
            case 11:
                if (mb6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return etb.p1(f2, etb.v0(etb.d6, atbVar));
            case 12:
                if (!mb6.e(256)) {
                    return etb.w0(null, etb.G8, false);
                }
                int w0 = etb.w0(null, etb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return etb.p1(f3, w0);
            case 13:
                if (mb6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return izd.m(f4, etb.v0(etb.d6, atbVar), etb.v0(etb.Je, atbVar));
            case 14:
                if (mb6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return izd.m(f5, etb.v0(etb.a7, atbVar), etb.v0(etb.d6, atbVar));
            case 15:
                if (mb6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return izd.m(f6, etb.v0(etb.d6, atbVar), etb.v0(etb.Ql, atbVar));
            case 16:
                if (mb6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return izd.m(f7, etb.v0(etb.d6, atbVar), etb.v0(etb.Ql, atbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return etb.p1(0.88f, etb.v0(etb.d6, atbVar));
            case 20:
                if (mb6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return etb.p1(f8, etb.v0(etb.wj, atbVar));
            case 21:
                int v02 = etb.v0(etb.h5, atbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return etb.p1(f9, v02);
            case 22:
                return etb.p1(0.075f, -16777216);
            case 23:
                int v03 = etb.v0(etb.G8, atbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return etb.p1(f10, v03);
            case 24:
                if (mb6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return izd.m(f11, etb.v0(etb.d6, atbVar), etb.v0(etb.Pl, atbVar));
            case 25:
                if (mb6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return etb.p1(f12, etb.v0(etb.d6, atbVar));
            case 26:
                return etb.p1(0.78f, etb.v0(etb.h5, atbVar));
            case 27:
                return etb.p1(0.7f, etb.v0(etb.d6, atbVar));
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
