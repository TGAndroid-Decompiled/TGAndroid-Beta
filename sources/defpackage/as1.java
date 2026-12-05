package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class as1 extends lp {
    public final byte c;
    public final Object d;

    public as1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        e97 e97Var;
        z87 u7;
        int i3;
        w87 d;
        e97 e97Var2;
        z87 c;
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
                if (i < i9 || i >= ku1Var.L || (i2 = i - i9) < 0 || i2 >= ku1Var.G().size() || (u7 = bw1Var.u7((e97Var = (e97) bw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(e97Var).i;
            case 1:
                u32 u32Var = (u32) obj;
                int i10 = u32Var.K;
                byte b2 = u32Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = pl.M(5.0f);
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
                        i8 = pl.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                my3 my3Var = (my3) obj;
                if (my3Var.Y.c.E(i) == null) {
                    return my3Var.J;
                }
                my3Var.z1();
                return my3Var.R.get(i);
            case 4:
                ty3 ty3Var = (ty3) obj;
                if (ty3Var.c.d(i) == 2) {
                    return 1;
                }
                return ty3Var.h;
            case 5:
                y34 y34Var = (y34) obj;
                s44 s44Var = y34Var.Y;
                if (i == 0) {
                    s44Var.o0.getClass();
                }
                yd9 adapter = s44Var.i0.getAdapter();
                x34 x34Var = s44Var.k0;
                if (adapter == x34Var && x34Var.y.isEmpty()) {
                    return y34Var.J;
                }
                s44Var.o0.getClass();
                y34Var.z1();
                return y34Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((cx4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                q15 q15Var = (q15) obj;
                r94 r94Var = q15Var.Y1;
                ahc ahcVar = q15Var.P1;
                if (ahcVar != null && i != 0) {
                    rfc G = ahcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return r94Var.J;
                    }
                    return i3;
                }
                return r94Var.J;
            case 8:
                a38 a38Var = (a38) obj;
                int size = (a38Var.u0.size() - 1) - i;
                z87 z87Var = a38Var.v0;
                if (z87Var == null || size < 0 || size >= z87Var.d.size() || (d = z87Var.d((e97) z87Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                aa7 aa7Var = (aa7) obj;
                if (i < 0 || i >= aa7Var.r.f.size() || (c = aa7Var.c((e97Var2 = (e97) aa7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(e97Var2).i;
            case 10:
                eb7 eb7Var = (eb7) obj;
                ArrayList arrayList = eb7Var.N;
                e97 e97Var3 = (e97) arrayList.get((arrayList.size() - 1) - i);
                z87 j = eb7Var.j(e97Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(e97Var3).i;
            case 11:
                ia8 ia8Var = (ia8) obj;
                if ((i < ia8Var.c0 || i >= ia8Var.d0) && (i < ia8Var.e0 || i >= ia8Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                sf8 sf8Var = (sf8) obj;
                if (sf8Var.M.d(i) != 1 && !sf8Var.Z && (sf8Var.K != null || !TextUtils.isEmpty(sf8Var.w))) {
                    int i12 = sf8Var.S;
                    byte b4 = sf8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = pl.M(2.0f);
                    }
                    return i12 + i8;
                }
                return sf8Var.N.J;
            case 13:
                j69 j69Var = (j69) obj;
                if (j69Var.e.d(i) != 0) {
                    return 1;
                }
                return j69Var.r;
            case 14:
                rfc G2 = ((dk9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                z8a z8aVar = (z8a) obj;
                r94 r94Var2 = z8aVar.R1;
                ahc ahcVar2 = z8aVar.X1;
                if (ahcVar2 == null) {
                    return r94Var2.J;
                }
                rfc G3 = ahcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return r94Var2.J;
                }
                return i5;
            case 16:
                c9a c9aVar = (c9a) obj;
                r94 r94Var3 = c9aVar.O1;
                ahc ahcVar3 = c9aVar.U1;
                if (ahcVar3 == null) {
                    return r94Var3.J;
                }
                rfc G4 = ahcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return r94Var3.J;
                }
                return i6;
            case 17:
                mya myaVar = (mya) obj;
                r94 r94Var4 = myaVar.Y1;
                hya hyaVar = myaVar.b2;
                if (hyaVar != null && i != 0) {
                    rfc G5 = hyaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return r94Var4.J;
                    }
                    return i7;
                }
                return r94Var4.J;
            default:
                zbb zbbVar = (zbb) obj;
                if ((zbbVar.M1 == null || !(zbbVar.j1.e.get(i) instanceof Integer)) && i != zbbVar.j1.h) {
                    return 1;
                }
                return zbbVar.j1.d;
        }
    }
}
