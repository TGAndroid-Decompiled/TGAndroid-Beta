package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class v00 implements yb6, md, rub, sub, km0, av7 {
    public final byte a;

    public v00(byte b) {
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
        r40 r40Var;
        switch (this.a) {
            case 2:
                gc3 gc3Var = (gc3) obj;
                ic3 ic3Var = gc3Var.a;
                if (gc3Var == ic3Var.j && ic3Var.n != null) {
                    dj2 dj2Var = ic3Var.p;
                    int i = dj2Var.b;
                    if (i != -1) {
                        long j2 = ((p10) dj2Var.e).f / i;
                        h50 h50Var = ic3Var.t;
                        h50Var.getClass();
                        j = gic.Z(h50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ic3Var.n.A0(gic.i0(j), ((p10) ic3Var.p.e).f, SystemClock.elapsedRealtime() - ic3Var.Z);
                    return;
                }
                return;
            case 3:
                r40 r40Var2 = ((gc3) obj).a.n;
                if (r40Var2 != null) {
                    r40Var2.s(new jj5((byte) 14));
                    return;
                }
                return;
            case 4:
                gc3 gc3Var2 = (gc3) obj;
                ic3 ic3Var2 = gc3Var2.a;
                if (gc3Var2 == ic3Var2.j && (r40Var = ic3Var2.n) != null && ic3Var2.R) {
                    r40Var.u0();
                    return;
                }
                return;
            case 5:
                gc3 gc3Var3 = (gc3) obj;
                ic3 ic3Var3 = gc3Var3.a;
                if (gc3Var3 == ic3Var3.j && ic3Var3.P) {
                    ic3Var3.Q = true;
                    return;
                }
                return;
            default:
                r40 r40Var3 = ((fc3) obj).a.n;
                if (r40Var3 != null) {
                    r40Var3.Y();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(rtb rtbVar, boolean z) {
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
                if (fc6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = wtb.v0(wtb.d6, rtbVar);
                if (z) {
                    return wtb.p1(0.9f, -15658735);
                }
                return h0e.m(f, v0, -14145496);
            case 11:
                if (fc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return wtb.p1(f2, wtb.v0(wtb.d6, rtbVar));
            case 12:
                if (!fc6.e(256)) {
                    return wtb.w0(null, wtb.G8, false);
                }
                int w0 = wtb.w0(null, wtb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return wtb.p1(f3, w0);
            case 13:
                if (fc6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return h0e.m(f4, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Je, rtbVar));
            case 14:
                if (fc6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return h0e.m(f5, wtb.v0(wtb.a7, rtbVar), wtb.v0(wtb.d6, rtbVar));
            case 15:
                if (fc6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return h0e.m(f6, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Ql, rtbVar));
            case 16:
                if (fc6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return h0e.m(f7, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Ql, rtbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return wtb.p1(0.88f, wtb.v0(wtb.d6, rtbVar));
            case 20:
                if (fc6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return wtb.p1(f8, wtb.v0(wtb.wj, rtbVar));
            case 21:
                int v02 = wtb.v0(wtb.h5, rtbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return wtb.p1(f9, v02);
            case 22:
                return wtb.p1(0.075f, -16777216);
            case 23:
                int v03 = wtb.v0(wtb.G8, rtbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return wtb.p1(f10, v03);
            case 24:
                if (fc6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return h0e.m(f11, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Pl, rtbVar));
            case 25:
                if (fc6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return wtb.p1(f12, wtb.v0(wtb.d6, rtbVar));
            case 26:
                return wtb.p1(0.78f, wtb.v0(wtb.h5, rtbVar));
            case 27:
                return wtb.p1(0.7f, wtb.v0(wtb.d6, rtbVar));
            default:
                fc6.e(262144);
                return 0;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
    }
}
