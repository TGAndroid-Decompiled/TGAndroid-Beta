package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class as1 extends kp {
    public final byte c;
    public final Object d;

    public as1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        s87 s87Var;
        n87 u7;
        int i3;
        k87 d;
        s87 s87Var2;
        n87 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                ku1 ku1Var = bw1Var.D0;
                int i9 = ku1Var.K;
                if (i < i9 || i >= ku1Var.L || (i2 = i - i9) < 0 || i2 >= ku1Var.G().size() || (u7 = bw1Var.u7((s87Var = (s87) bw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(s87Var).i;
            case 1:
                u32 u32Var = (u32) obj;
                int i10 = u32Var.K;
                byte b2 = u32Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = ol.M(5.0f);
                }
                return i10 + i8;
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if (i != chatAttachAlertPhotoLayout.S.n - 1 && ((!chatAttachAlertPhotoLayout.b1 && !chatAttachAlertPhotoLayout.a1) || i != 0)) {
                    if (chatAttachAlertPhotoLayout.a1) {
                        i--;
                    }
                    int i11 = chatAttachAlertPhotoLayout.W0;
                    byte b3 = chatAttachAlertPhotoLayout.Y0;
                    if (i % b3 != b3 - 1) {
                        i8 = ol.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                ky3 ky3Var = (ky3) obj;
                if (ky3Var.Y.c.E(i) == null) {
                    return ky3Var.J;
                }
                ky3Var.z1();
                return ky3Var.R.get(i);
            case 4:
                ry3 ry3Var = (ry3) obj;
                if (ry3Var.c.d(i) == 2) {
                    return 1;
                }
                return ry3Var.h;
            case 5:
                x34 x34Var = (x34) obj;
                r44 r44Var = x34Var.Y;
                if (i == 0) {
                    r44Var.o0.getClass();
                }
                rc9 adapter = r44Var.i0.getAdapter();
                w34 w34Var = r44Var.k0;
                if (adapter == w34Var && w34Var.y.isEmpty()) {
                    return x34Var.J;
                }
                r44Var.o0.getClass();
                x34Var.z1();
                return x34Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((rw4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                g15 g15Var = (g15) obj;
                r94 r94Var = g15Var.Y1;
                kfc kfcVar = g15Var.P1;
                if (kfcVar != null && i != 0) {
                    bec G = kfcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return r94Var.J;
                    }
                    return i3;
                }
                return r94Var.J;
            case 8:
                s18 s18Var = (s18) obj;
                int size = (s18Var.u0.size() - 1) - i;
                n87 n87Var = s18Var.v0;
                if (n87Var == null || size < 0 || size >= n87Var.d.size() || (d = n87Var.d((s87) n87Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                o97 o97Var = (o97) obj;
                if (i < 0 || i >= o97Var.r.f.size() || (c = o97Var.c((s87Var2 = (s87) o97Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(s87Var2).i;
            case 10:
                sa7 sa7Var = (sa7) obj;
                ArrayList arrayList = sa7Var.N;
                s87 s87Var3 = (s87) arrayList.get((arrayList.size() - 1) - i);
                n87 j = sa7Var.j(s87Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(s87Var3).i;
            case 11:
                z88 z88Var = (z88) obj;
                if ((i < z88Var.c0 || i >= z88Var.d0) && (i < z88Var.e0 || i >= z88Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                je8 je8Var = (je8) obj;
                if (je8Var.M.d(i) != 1 && !je8Var.Z && (je8Var.K != null || !TextUtils.isEmpty(je8Var.w))) {
                    int i12 = je8Var.S;
                    byte b4 = je8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = ol.M(2.0f);
                    }
                    return i12 + i8;
                }
                return je8Var.N.J;
            case 13:
                z49 z49Var = (z49) obj;
                if (z49Var.e.d(i) != 0) {
                    return 1;
                }
                return z49Var.r;
            case 14:
                bec G2 = ((wi9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                r7a r7aVar = (r7a) obj;
                r94 r94Var2 = r7aVar.R1;
                kfc kfcVar2 = r7aVar.X1;
                if (kfcVar2 == null) {
                    return r94Var2.J;
                }
                bec G3 = kfcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return r94Var2.J;
                }
                return i5;
            case 16:
                u7a u7aVar = (u7a) obj;
                r94 r94Var3 = u7aVar.O1;
                kfc kfcVar3 = u7aVar.U1;
                if (kfcVar3 == null) {
                    return r94Var3.J;
                }
                bec G4 = kfcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return r94Var3.J;
                }
                return i6;
            case 17:
                xwa xwaVar = (xwa) obj;
                r94 r94Var4 = xwaVar.Y1;
                swa swaVar = xwaVar.b2;
                if (swaVar != null && i != 0) {
                    bec G5 = swaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return r94Var4.J;
                    }
                    return i7;
                }
                return r94Var4.J;
            default:
                mab mabVar = (mab) obj;
                if ((mabVar.M1 == null || !(mabVar.j1.e.get(i) instanceof Integer)) && i != mabVar.j1.h) {
                    return 1;
                }
                return mabVar.j1.d;
        }
    }
}
