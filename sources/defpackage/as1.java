package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class as1 extends yp {
    public final byte c;
    public final Object d;

    public as1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        s67 s67Var;
        n67 v7;
        int i3;
        k67 d;
        s67 s67Var2;
        n67 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                iu1 iu1Var = zv1Var.D0;
                int i9 = iu1Var.K;
                if (i < i9 || i >= iu1Var.L || (i2 = i - i9) < 0 || i2 >= iu1Var.G().size() || (v7 = zv1Var.v7((s67Var = (s67) zv1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return v7.d(s67Var).i;
            case 1:
                n32 n32Var = (n32) obj;
                int i10 = n32Var.r;
                byte b2 = n32Var.x;
                if (i % b2 != b2 - 1) {
                    i8 = hm.L(5.0f);
                }
                return i10 + i8;
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if (i != chatAttachAlertPhotoLayout.H.n - 1 && ((!chatAttachAlertPhotoLayout.Q0 && !chatAttachAlertPhotoLayout.P0) || i != 0)) {
                    if (chatAttachAlertPhotoLayout.P0) {
                        i--;
                    }
                    int i11 = chatAttachAlertPhotoLayout.L0;
                    byte b3 = chatAttachAlertPhotoLayout.N0;
                    if (i % b3 != b3 - 1) {
                        i8 = hm.L(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.G.J;
            case 3:
                nx3 nx3Var = (nx3) obj;
                if (nx3Var.Y.c.E(i) == null) {
                    return nx3Var.J;
                }
                nx3Var.z1();
                return nx3Var.R.get(i);
            case 4:
                ux3 ux3Var = (ux3) obj;
                if (ux3Var.c.d(i) == 2) {
                    return 1;
                }
                return ux3Var.h;
            case 5:
                z24 z24Var = (z24) obj;
                t34 t34Var = z24Var.Y;
                if (i == 0) {
                    t34Var.o0.getClass();
                }
                aa9 adapter = t34Var.i0.getAdapter();
                y24 y24Var = t34Var.k0;
                if (adapter == y24Var && y24Var.y.isEmpty()) {
                    return z24Var.J;
                }
                t34Var.o0.getClass();
                z24Var.z1();
                return z24Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((cv4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                rz4 rz4Var = (rz4) obj;
                t84 t84Var = rz4Var.c2;
                ncc nccVar = rz4Var.T1;
                if (nccVar != null && i != 0) {
                    ebc G = nccVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return t84Var.J;
                    }
                    return i3;
                }
                return t84Var.J;
            case 8:
                cz7 cz7Var = (cz7) obj;
                int size = (cz7Var.u0.size() - 1) - i;
                n67 n67Var = cz7Var.v0;
                if (n67Var == null || size < 0 || size >= n67Var.d.size() || (d = n67Var.d((s67) n67Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                n77 n77Var = (n77) obj;
                if (i < 0 || i >= n77Var.r.f.size() || (c = n77Var.c((s67Var2 = (s67) n77Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(s67Var2).i;
            case 10:
                r87 r87Var = (r87) obj;
                ArrayList arrayList = r87Var.N;
                s67 s67Var3 = (s67) arrayList.get((arrayList.size() - 1) - i);
                n67 j = r87Var.j(s67Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(s67Var3).i;
            case 11:
                i68 i68Var = (i68) obj;
                if ((i < i68Var.c0 || i >= i68Var.d0) && (i < i68Var.e0 || i >= i68Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                sb8 sb8Var = (sb8) obj;
                if (sb8Var.M.d(i) != 1 && !sb8Var.Z && (sb8Var.K != null || !TextUtils.isEmpty(sb8Var.w))) {
                    int i12 = sb8Var.S;
                    byte b4 = sb8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = hm.L(2.0f);
                    }
                    return i12 + i8;
                }
                return sb8Var.N.J;
            case 13:
                g29 g29Var = (g29) obj;
                if (g29Var.e.d(i) != 0) {
                    return 1;
                }
                return g29Var.r;
            case 14:
                ebc G2 = ((gg9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                z4a z4aVar = (z4a) obj;
                t84 t84Var2 = z4aVar.V1;
                ncc nccVar2 = z4aVar.b2;
                if (nccVar2 == null) {
                    return t84Var2.J;
                }
                ebc G3 = nccVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return t84Var2.J;
                }
                return i5;
            case 16:
                c5a c5aVar = (c5a) obj;
                t84 t84Var3 = c5aVar.S1;
                ncc nccVar3 = c5aVar.Y1;
                if (nccVar3 == null) {
                    return t84Var3.J;
                }
                ebc G4 = nccVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return t84Var3.J;
                }
                return i6;
            case 17:
                bua buaVar = (bua) obj;
                t84 t84Var4 = buaVar.c2;
                wta wtaVar = buaVar.f2;
                if (wtaVar != null && i != 0) {
                    ebc G5 = wtaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return t84Var4.J;
                    }
                    return i7;
                }
                return t84Var4.J;
            default:
                p7b p7bVar = (p7b) obj;
                if ((p7bVar.Q1 == null || !(p7bVar.n1.e.get(i) instanceof Integer)) && i != p7bVar.n1.h) {
                    return 1;
                }
                return p7bVar.n1.d;
        }
    }
}
