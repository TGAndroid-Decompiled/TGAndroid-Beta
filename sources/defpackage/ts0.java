package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ts0 extends kq {
    public final byte c;
    public final Object d;

    public ts0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        xa7 xa7Var;
        ra7 D7;
        int i3;
        oa7 e;
        xa7 xa7Var2;
        ra7 c;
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
                ((bt0) obj).n.getClass();
                return 1;
            case 1:
                yv1 yv1Var = (yv1) obj;
                ku1 ku1Var = yv1Var.H0;
                int i10 = ku1Var.N;
                if (i < i10 || i >= ku1Var.O || (i2 = i - i10) < 0 || i2 >= ku1Var.G().size() || (D7 = yv1Var.D7((xa7Var = (xa7) yv1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return D7.e(xa7Var).i;
            case 2:
                t32 t32Var = (t32) obj;
                int i11 = t32Var.N;
                byte b2 = t32Var.Q;
                if (i % b2 != b2 - 1) {
                    i9 = nm.M(5.0f);
                }
                return i11 + i9;
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d != 2 && d != 7 && d != 8) {
                    return 1;
                }
                return chatAttachAlertPhotoLayout.U.J;
            case 4:
                d04 d04Var = (d04) obj;
                if (d04Var.Y.c.E(i) == null) {
                    return d04Var.J;
                }
                d04Var.z1();
                return d04Var.R.get(i);
            case 5:
                k04 k04Var = (k04) obj;
                if (k04Var.c.d(i) == 2) {
                    return 1;
                }
                return k04Var.h;
            case 6:
                t54 t54Var = (t54) obj;
                f44 f44Var = t54Var.V;
                m34 m34Var = t54Var.U;
                of9 adapter = t54Var.T.getAdapter();
                u44 u44Var = t54Var.W;
                if (adapter == u44Var) {
                    int d2 = u44Var.d(i);
                    if (d2 != 1 && d2 != 3 && d2 != 2 && d2 != 4 && d2 != 5) {
                        return 1;
                    }
                    return m34Var.J;
                } else if ((!t54Var.h0 || i != 0) && i != f44Var.d && i != f44Var.c && i != f44Var.f && f44Var.r.indexOfKey(i) < 0 && f44Var.w.indexOfKey(i) < 0) {
                    return 1;
                } else {
                    return m34Var.J;
                }
            case 7:
                a54 a54Var = (a54) obj;
                t54 t54Var2 = a54Var.Y;
                if (i == 0) {
                    t54Var2.r0.getClass();
                }
                of9 adapter2 = t54Var2.l0.getAdapter();
                z44 z44Var = t54Var2.n0;
                if (adapter2 == z44Var && z44Var.y.isEmpty()) {
                    return a54Var.J;
                }
                t54Var2.r0.getClass();
                a54Var.z1();
                return a54Var.R.get(i);
            case 8:
                if (i == 0 || i == 1 || i == ((cz4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 9:
                w45 w45Var = (w45) obj;
                hb4 hb4Var = w45Var.b2;
                o4f o4fVar = w45Var.S1;
                if (o4fVar != null && i != 0) {
                    d3f G = o4fVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return hb4Var.J;
                    }
                    return i3;
                }
                return hb4Var.J;
            case 10:
                q58 q58Var = (q58) obj;
                int size = (q58Var.x0.size() - 1) - i;
                ra7 ra7Var = q58Var.y0;
                if (ra7Var == null || size < 0 || size >= ra7Var.d.size() || (e = ra7Var.e((xa7) ra7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 11:
                qb7 qb7Var = (qb7) obj;
                if (i < 0 || i >= qb7Var.r.f.size() || (c = qb7Var.c((xa7Var2 = (xa7) qb7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(xa7Var2).i;
            case 12:
                vc7 vc7Var = (vc7) obj;
                ArrayList arrayList = vc7Var.Q;
                xa7 xa7Var3 = (xa7) arrayList.get((arrayList.size() - 1) - i);
                ra7 j = vc7Var.j(xa7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.e(xa7Var3).i;
            case 13:
                mc8 mc8Var = (mc8) obj;
                if ((i < mc8Var.f0 || i >= mc8Var.g0) && (i < mc8Var.h0 || i >= mc8Var.i0)) {
                    return 3;
                }
                return 1;
            case 14:
                sh8 sh8Var = (sh8) obj;
                if (sh8Var.P.d(i) != 1 && !sh8Var.c0 && (sh8Var.N != null || !TextUtils.isEmpty(sh8Var.w))) {
                    int i12 = sh8Var.V;
                    byte b3 = sh8Var.k0;
                    if (i % b3 != b3 - 1) {
                        i9 = nm.M(2.0f);
                    }
                    return i12 + i9;
                }
                return sh8Var.Q.J;
            case 15:
                g89 g89Var = (g89) obj;
                if (g89Var.e.d(i) != 0) {
                    return 1;
                }
                return g89Var.r;
            case 16:
                d3f G2 = ((nl9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 17:
                iaa iaaVar = (iaa) obj;
                hb4 hb4Var2 = iaaVar.U1;
                o4f o4fVar2 = iaaVar.a2;
                if (o4fVar2 == null) {
                    return hb4Var2.J;
                }
                d3f G3 = o4fVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return hb4Var2.J;
                }
                return i5;
            case 18:
                laa laaVar = (laa) obj;
                hb4 hb4Var3 = laaVar.R1;
                o4f o4fVar3 = laaVar.X1;
                if (o4fVar3 == null) {
                    return hb4Var3.J;
                }
                d3f G4 = o4fVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return hb4Var3.J;
                }
                return i6;
            case 19:
                gza gzaVar = (gza) obj;
                hb4 hb4Var4 = gzaVar.b2;
                xb xbVar = gzaVar.e2;
                if (xbVar != null && i != 0) {
                    d3f G5 = xbVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return hb4Var4.J;
                    }
                    return i7;
                }
                return hb4Var4.J;
            case 20:
                tcb tcbVar = (tcb) obj;
                if ((tcbVar.P1 == null || !(tcbVar.m1.e.get(i) instanceof Integer)) && i != tcbVar.m1.h) {
                    return 1;
                }
                return tcbVar.m1.d;
            case 21:
                g1f g1fVar = (g1f) obj;
                of9 adapter3 = g1fVar.n.getAdapter();
                f1f f1fVar = g1fVar.s;
                if (adapter3 == f1fVar) {
                    if (!(f1fVar.d.get(i) instanceof Integer) && i < f1fVar.x) {
                        return 1;
                    }
                    return f1fVar.w;
                }
                zcb zcbVar = g1fVar.w;
                SparseArray sparseArray = zcbVar.s;
                if (i != zcbVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
                    return 1;
                }
                return zcbVar.e.g();
            default:
                d3f G6 = ((a5f) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
