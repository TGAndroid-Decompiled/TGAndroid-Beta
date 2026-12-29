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
        dc7 dc7Var;
        xb7 D7;
        int i3;
        ub7 e;
        dc7 dc7Var2;
        xb7 c;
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
                lu1 lu1Var = yv1Var.H0;
                int i10 = lu1Var.N;
                if (i < i10 || i >= lu1Var.O || (i2 = i - i10) < 0 || i2 >= lu1Var.G().size() || (D7 = yv1Var.D7((dc7Var = (dc7) yv1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return D7.e(dc7Var).i;
            case 2:
                u32 u32Var = (u32) obj;
                int i11 = u32Var.N;
                byte b2 = u32Var.Q;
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
                e04 e04Var = (e04) obj;
                if (e04Var.Y.c.E(i) == null) {
                    return e04Var.J;
                }
                e04Var.z1();
                return e04Var.R.get(i);
            case 5:
                l04 l04Var = (l04) obj;
                if (l04Var.c.d(i) == 2) {
                    return 1;
                }
                return l04Var.h;
            case 6:
                u54 u54Var = (u54) obj;
                g44 g44Var = u54Var.V;
                n34 n34Var = u54Var.U;
                gh9 adapter = u54Var.T.getAdapter();
                v44 v44Var = u54Var.W;
                if (adapter == v44Var) {
                    int d2 = v44Var.d(i);
                    if (d2 != 1 && d2 != 3 && d2 != 2 && d2 != 4 && d2 != 5) {
                        return 1;
                    }
                    return n34Var.J;
                } else if ((!u54Var.h0 || i != 0) && i != g44Var.d && i != g44Var.c && i != g44Var.f && g44Var.r.indexOfKey(i) < 0 && g44Var.w.indexOfKey(i) < 0) {
                    return 1;
                } else {
                    return n34Var.J;
                }
            case 7:
                b54 b54Var = (b54) obj;
                u54 u54Var2 = b54Var.Y;
                if (i == 0) {
                    u54Var2.r0.getClass();
                }
                gh9 adapter2 = u54Var2.l0.getAdapter();
                a54 a54Var = u54Var2.n0;
                if (adapter2 == a54Var && a54Var.y.isEmpty()) {
                    return b54Var.J;
                }
                u54Var2.r0.getClass();
                b54Var.z1();
                return b54Var.R.get(i);
            case 8:
                if (i == 0 || i == 1 || i == ((dz4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 9:
                x45 x45Var = (x45) obj;
                ib4 ib4Var = x45Var.b2;
                f8f f8fVar = x45Var.S1;
                if (f8fVar != null && i != 0) {
                    v6f G = f8fVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return ib4Var.J;
                    }
                    return i3;
                }
                return ib4Var.J;
            case 10:
                i78 i78Var = (i78) obj;
                int size = (i78Var.x0.size() - 1) - i;
                xb7 xb7Var = i78Var.y0;
                if (xb7Var == null || size < 0 || size >= xb7Var.d.size() || (e = xb7Var.e((dc7) xb7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 11:
                wc7 wc7Var = (wc7) obj;
                if (i < 0 || i >= wc7Var.r.f.size() || (c = wc7Var.c((dc7Var2 = (dc7) wc7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(dc7Var2).i;
            case 12:
                be7 be7Var = (be7) obj;
                ArrayList arrayList = be7Var.Q;
                dc7 dc7Var3 = (dc7) arrayList.get((arrayList.size() - 1) - i);
                xb7 j = be7Var.j(dc7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.e(dc7Var3).i;
            case 13:
                fe8 fe8Var = (fe8) obj;
                if ((i < fe8Var.f0 || i >= fe8Var.g0) && (i < fe8Var.h0 || i >= fe8Var.i0)) {
                    return 3;
                }
                return 1;
            case 14:
                kj8 kj8Var = (kj8) obj;
                if (kj8Var.P.d(i) != 1 && !kj8Var.c0 && (kj8Var.N != null || !TextUtils.isEmpty(kj8Var.w))) {
                    int i12 = kj8Var.V;
                    byte b3 = kj8Var.k0;
                    if (i % b3 != b3 - 1) {
                        i9 = nm.M(2.0f);
                    }
                    return i12 + i9;
                }
                return kj8Var.Q.J;
            case 15:
                z99 z99Var = (z99) obj;
                if (z99Var.e.d(i) != 0) {
                    return 1;
                }
                return z99Var.r;
            case 16:
                v6f G2 = ((gn9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 17:
                dca dcaVar = (dca) obj;
                ib4 ib4Var2 = dcaVar.U1;
                f8f f8fVar2 = dcaVar.a2;
                if (f8fVar2 == null) {
                    return ib4Var2.J;
                }
                v6f G3 = f8fVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return ib4Var2.J;
                }
                return i5;
            case 18:
                gca gcaVar = (gca) obj;
                ib4 ib4Var3 = gcaVar.R1;
                f8f f8fVar3 = gcaVar.X1;
                if (f8fVar3 == null) {
                    return ib4Var3.J;
                }
                v6f G4 = f8fVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return ib4Var3.J;
                }
                return i6;
            case 19:
                a1b a1bVar = (a1b) obj;
                ib4 ib4Var4 = a1bVar.b2;
                xb xbVar = a1bVar.e2;
                if (xbVar != null && i != 0) {
                    v6f G5 = xbVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return ib4Var4.J;
                    }
                    return i7;
                }
                return ib4Var4.J;
            case 20:
                meb mebVar = (meb) obj;
                if ((mebVar.P1 == null || !(mebVar.m1.e.get(i) instanceof Integer)) && i != mebVar.m1.h) {
                    return 1;
                }
                return mebVar.m1.d;
            case 21:
                y4f y4fVar = (y4f) obj;
                gh9 adapter3 = y4fVar.n.getAdapter();
                x4f x4fVar = y4fVar.s;
                if (adapter3 == x4fVar) {
                    if (!(x4fVar.d.get(i) instanceof Integer) && i < x4fVar.x) {
                        return 1;
                    }
                    return x4fVar.w;
                }
                seb sebVar = y4fVar.w;
                SparseArray sparseArray = sebVar.s;
                if (i != sebVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
                    return 1;
                }
                return sebVar.e.h();
            default:
                v6f G6 = ((r8f) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
