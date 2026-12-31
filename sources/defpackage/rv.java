package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class rv extends mq {
    public final byte c;
    public final Object d;

    public rv(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        z77 z77Var;
        u77 D7;
        dpd dpdVar;
        rzc rzcVar;
        int i3;
        r77 e;
        z77 z77Var2;
        u77 c;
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
                uv uvVar = (uv) obj;
                ArrayList<wjc> arrayList = uvVar.s.items;
                return ((r77) uvVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
            case 1:
                ((qs0) obj).n.getClass();
                return 1;
            case 2:
                wu1 wu1Var = (wu1) obj;
                nt1 nt1Var = wu1Var.H0;
                int i10 = nt1Var.N;
                if (i < i10 || i >= nt1Var.O || (i2 = i - i10) < 0 || i2 >= nt1Var.G().size() || (D7 = wu1Var.D7((z77Var = (z77) wu1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return D7.e(z77Var).i;
            case 3:
                q22 q22Var = (q22) obj;
                int i11 = q22Var.N;
                byte b2 = q22Var.Q;
                if (i % b2 != b2 - 1) {
                    i9 = pm.M(5.0f);
                }
                return i11 + i9;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d != 2 && d != 7 && d != 8) {
                    return 1;
                }
                return chatAttachAlertPhotoLayout.U.J;
            case 5:
                ny3 ny3Var = (ny3) obj;
                if (ny3Var.Y.c.E(i) == null) {
                    return ny3Var.J;
                }
                ny3Var.z1();
                return ny3Var.R.get(i);
            case 6:
                uy3 uy3Var = (uy3) obj;
                if (uy3Var.c.d(i) == 2) {
                    return 1;
                }
                return uy3Var.h;
            case 7:
                l04 l04Var = (l04) obj;
                va5 va5Var = l04Var.w1;
                c04 c04Var = l04Var.n1;
                mx mxVar = l04Var.p1;
                if (mxVar.getAdapter() != null && mxVar.getAdapter().d(i) == 1) {
                    int i12 = 0;
                    while (true) {
                        ArrayList[] arrayListArr = c04Var.c;
                        if (i9 < arrayListArr.length) {
                            int size = arrayListArr[i9].size();
                            if (c04Var.c.length > 1) {
                                size = Math.min(va5Var.J << 1, size);
                            }
                            i12 += size + 2;
                            if (i >= i12) {
                                i9++;
                            }
                        }
                    }
                    ArrayList arrayList2 = c04Var.b;
                    if (arrayList2 != null && i9 < arrayList2.size()) {
                        dpdVar = (dpd) c04Var.b.get(i9);
                    } else {
                        dpdVar = null;
                    }
                    if (dpdVar != null && (rzcVar = dpdVar.set) != null && !rzcVar.emojis) {
                        return 8;
                    }
                    return 5;
                }
                return va5Var.J;
            case 8:
                w34 w34Var = (w34) obj;
                l24 l24Var = w34Var.V;
                t14 t14Var = w34Var.U;
                vb9 adapter = w34Var.T.getAdapter();
                z24 z24Var = w34Var.W;
                if (adapter == z24Var) {
                    int d2 = z24Var.d(i);
                    if (d2 != 1 && d2 != 3 && d2 != 2 && d2 != 4 && d2 != 5) {
                        return 1;
                    }
                    return t14Var.J;
                } else if ((!w34Var.h0 || i != 0) && i != l24Var.d && i != l24Var.c && i != l24Var.f && l24Var.r.indexOfKey(i) < 0 && l24Var.w.indexOfKey(i) < 0) {
                    return 1;
                } else {
                    return t14Var.J;
                }
            case 9:
                f34 f34Var = (f34) obj;
                w34 w34Var2 = f34Var.Y;
                if (i == 0) {
                    w34Var2.r0.getClass();
                }
                vb9 adapter2 = w34Var2.l0.getAdapter();
                e34 e34Var = w34Var2.n0;
                if (adapter2 == e34Var && e34Var.y.isEmpty()) {
                    return f34Var.J;
                }
                w34Var2.r0.getClass();
                f34Var.z1();
                return f34Var.R.get(i);
            case 10:
                if (i == 0 || i == 1 || i == ((nw4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 11:
                d25 d25Var = (d25) obj;
                h94 h94Var = d25Var.b2;
                kgf kgfVar = d25Var.S1;
                if (kgfVar != null && i != 0) {
                    aff G = kgfVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return h94Var.J;
                    }
                    return i3;
                }
                return h94Var.J;
            case 12:
                y28 y28Var = (y28) obj;
                int size2 = (y28Var.x0.size() - 1) - i;
                u77 u77Var = y28Var.y0;
                if (u77Var == null || size2 < 0 || size2 >= u77Var.d.size() || (e = u77Var.e((z77) u77Var.d.get(size2))) == null) {
                    return 1000;
                }
                return e.i;
            case 13:
                s87 s87Var = (s87) obj;
                if (i < 0 || i >= s87Var.r.f.size() || (c = s87Var.c((z77Var2 = (z77) s87Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(z77Var2).i;
            case 14:
                w97 w97Var = (w97) obj;
                ArrayList arrayList3 = w97Var.Q;
                z77 z77Var3 = (z77) arrayList3.get((arrayList3.size() - 1) - i);
                u77 j = w97Var.j(z77Var3);
                if (j == null) {
                    return 1000;
                }
                return j.e(z77Var3).i;
            case 15:
                o98 o98Var = (o98) obj;
                if ((i < o98Var.f0 || i >= o98Var.g0) && (i < o98Var.h0 || i >= o98Var.i0)) {
                    return 3;
                }
                return 1;
            case 16:
                pe8 pe8Var = (pe8) obj;
                if (pe8Var.P.d(i) != 1 && !pe8Var.c0 && (pe8Var.N != null || !TextUtils.isEmpty(pe8Var.w))) {
                    int i13 = pe8Var.V;
                    byte b3 = pe8Var.k0;
                    if (i % b3 != b3 - 1) {
                        i9 = pm.M(2.0f);
                    }
                    return i13 + i9;
                }
                return pe8Var.Q.J;
            case 17:
                r49 r49Var = (r49) obj;
                if (r49Var.e.d(i) != 0) {
                    return 1;
                }
                return r49Var.r;
            case 18:
                aff G2 = ((th9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 19:
                d6a d6aVar = (d6a) obj;
                h94 h94Var2 = d6aVar.U1;
                kgf kgfVar2 = d6aVar.a2;
                if (kgfVar2 == null) {
                    return h94Var2.J;
                }
                aff G3 = kgfVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return h94Var2.J;
                }
                return i5;
            case 20:
                g6a g6aVar = (g6a) obj;
                h94 h94Var3 = g6aVar.R1;
                kgf kgfVar3 = g6aVar.X1;
                if (kgfVar3 == null) {
                    return h94Var3.J;
                }
                aff G4 = kgfVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return h94Var3.J;
                }
                return i6;
            case 21:
                iua iuaVar = (iua) obj;
                h94 h94Var4 = iuaVar.b2;
                zb zbVar = iuaVar.e2;
                if (zbVar != null && i != 0) {
                    aff G5 = zbVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return h94Var4.J;
                    }
                    return i7;
                }
                return h94Var4.J;
            case 22:
                l7b l7bVar = (l7b) obj;
                if ((l7bVar.P1 == null || !(l7bVar.m1.e.get(i) instanceof Integer)) && i != l7bVar.m1.h) {
                    return 1;
                }
                return l7bVar.m1.d;
            case 23:
                edf edfVar = (edf) obj;
                vb9 adapter3 = edfVar.n.getAdapter();
                ddf ddfVar = edfVar.s;
                if (adapter3 == ddfVar) {
                    if (!(ddfVar.d.get(i) instanceof Integer) && i < ddfVar.x) {
                        return 1;
                    }
                    return ddfVar.w;
                }
                p7b p7bVar = edfVar.w;
                SparseArray sparseArray = p7bVar.s;
                if (i != p7bVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
                    return 1;
                }
                return p7bVar.e.B();
            default:
                aff G6 = ((ugf) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
