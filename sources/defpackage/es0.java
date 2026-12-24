package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class es0 extends yp {
    public final byte c;
    public final Object d;

    public es0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        fc7 fc7Var;
        ac7 s7;
        int i3;
        xb7 e;
        fc7 fc7Var2;
        ac7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.c;
        int i9 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((ls0) obj).n.getClass();
                return 1;
            case 1:
                zv1 zv1Var = (zv1) obj;
                iu1 iu1Var = zv1Var.E0;
                int i10 = iu1Var.K;
                if (i < i10 || i >= iu1Var.L || (i2 = i - i10) < 0 || i2 >= iu1Var.G().size() || (s7 = zv1Var.s7((fc7Var = (fc7) zv1Var.E0.G().get(i2)))) == null) {
                    return 1000;
                }
                return s7.e(fc7Var).i;
            case 2:
                t32 t32Var = (t32) obj;
                int i11 = t32Var.K;
                byte b2 = t32Var.N;
                if (i % b2 != b2 - 1) {
                    i9 = bm.M(5.0f);
                }
                return i11 + i9;
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.S.d(i);
                if (d != 2 && d != 7 && d != 8) {
                    return 1;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 4:
                iz3 iz3Var = (iz3) obj;
                if (iz3Var.Y.c.E(i) == null) {
                    return iz3Var.J;
                }
                iz3Var.z1();
                return iz3Var.R.get(i);
            case 5:
                qz3 qz3Var = (qz3) obj;
                if (qz3Var.c.d(i) == 2) {
                    return 1;
                }
                return qz3Var.h;
            case 6:
                t44 t44Var = (t44) obj;
                n54 n54Var = t44Var.Y;
                if (i == 0) {
                    n54Var.o0.getClass();
                }
                gi9 adapter = n54Var.i0.getAdapter();
                s44 s44Var = n54Var.k0;
                if (adapter == s44Var && s44Var.y.isEmpty()) {
                    return t44Var.J;
                }
                n54Var.o0.getClass();
                t44Var.z1();
                return t44Var.R.get(i);
            case 7:
                if (i == 0 || i == 1 || i == ((hy4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 8:
                a45 a45Var = (a45) obj;
                ma4 ma4Var = a45Var.Y1;
                jmc jmcVar = a45Var.P1;
                if (jmcVar != null && i != 0) {
                    ykc G = jmcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return ma4Var.J;
                    }
                    return i3;
                }
                return ma4Var.J;
            case 9:
                c78 c78Var = (c78) obj;
                int size = (c78Var.u0.size() - 1) - i;
                ac7 ac7Var = c78Var.v0;
                if (ac7Var == null || size < 0 || size >= ac7Var.d.size() || (e = ac7Var.e((fc7) ac7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 10:
                bd7 bd7Var = (bd7) obj;
                if (i < 0 || i >= bd7Var.r.f.size() || (c = bd7Var.c((fc7Var2 = (fc7) bd7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(fc7Var2).i;
            case 11:
                fe7 fe7Var = (fe7) obj;
                ArrayList arrayList = fe7Var.N;
                fc7 fc7Var3 = (fc7) arrayList.get((arrayList.size() - 1) - i);
                ac7 j = fe7Var.j(fc7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.e(fc7Var3).i;
            case 12:
                he8 he8Var = (he8) obj;
                if ((i < he8Var.c0 || i >= he8Var.d0) && (i < he8Var.e0 || i >= he8Var.f0)) {
                    return 3;
                }
                return 1;
            case 13:
                rj8 rj8Var = (rj8) obj;
                if (rj8Var.M.d(i) != 1 && !rj8Var.Z && (rj8Var.K != null || !TextUtils.isEmpty(rj8Var.w))) {
                    int i12 = rj8Var.S;
                    byte b3 = rj8Var.h0;
                    if (i % b3 != b3 - 1) {
                        i9 = bm.M(2.0f);
                    }
                    return i12 + i9;
                }
                return rj8Var.N.J;
            case 14:
                qa9 qa9Var = (qa9) obj;
                if (qa9Var.e.d(i) != 0) {
                    return 1;
                }
                return qa9Var.r;
            case 15:
                ykc G2 = ((go9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 16:
                dda ddaVar = (dda) obj;
                ma4 ma4Var2 = ddaVar.R1;
                jmc jmcVar2 = ddaVar.X1;
                if (jmcVar2 == null) {
                    return ma4Var2.J;
                }
                ykc G3 = jmcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return ma4Var2.J;
                }
                return i5;
            case 17:
                gda gdaVar = (gda) obj;
                ma4 ma4Var3 = gdaVar.O1;
                jmc jmcVar3 = gdaVar.U1;
                if (jmcVar3 == null) {
                    return ma4Var3.J;
                }
                ykc G4 = jmcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return ma4Var3.J;
                }
                return i6;
            case 18:
                u2b u2bVar = (u2b) obj;
                ma4 ma4Var4 = u2bVar.Y1;
                p2b p2bVar = u2bVar.b2;
                if (p2bVar != null && i != 0) {
                    ykc G5 = p2bVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return ma4Var4.J;
                    }
                    return i7;
                }
                return ma4Var4.J;
            case 19:
                ngb ngbVar = (ngb) obj;
                if ((ngbVar.M1 == null || !(ngbVar.j1.e.get(i) instanceof Integer)) && i != ngbVar.j1.h) {
                    return 1;
                }
                return ngbVar.j1.d;
            default:
                ykc G6 = ((wmc) obj).S1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
