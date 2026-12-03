package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class bs1 extends lp {
    public final byte c;
    public final Object d;

    public bs1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        u87 u87Var;
        p87 u7;
        int i3;
        m87 d;
        u87 u87Var2;
        p87 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                cw1 cw1Var = (cw1) obj;
                lu1 lu1Var = cw1Var.D0;
                int i9 = lu1Var.K;
                if (i < i9 || i >= lu1Var.L || (i2 = i - i9) < 0 || i2 >= lu1Var.G().size() || (u7 = cw1Var.u7((u87Var = (u87) cw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(u87Var).i;
            case 1:
                v32 v32Var = (v32) obj;
                int i10 = v32Var.K;
                byte b2 = v32Var.N;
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
                ly3 ly3Var = (ly3) obj;
                if (ly3Var.Y.c.E(i) == null) {
                    return ly3Var.J;
                }
                ly3Var.z1();
                return ly3Var.R.get(i);
            case 4:
                sy3 sy3Var = (sy3) obj;
                if (sy3Var.c.d(i) == 2) {
                    return 1;
                }
                return sy3Var.h;
            case 5:
                y34 y34Var = (y34) obj;
                s44 s44Var = y34Var.Y;
                if (i == 0) {
                    s44Var.o0.getClass();
                }
                sc9 adapter = s44Var.i0.getAdapter();
                x34 x34Var = s44Var.k0;
                if (adapter == x34Var && x34Var.y.isEmpty()) {
                    return y34Var.J;
                }
                s44Var.o0.getClass();
                y34Var.z1();
                return y34Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((tw4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                i15 i15Var = (i15) obj;
                s94 s94Var = i15Var.Y1;
                lfc lfcVar = i15Var.P1;
                if (lfcVar != null && i != 0) {
                    cec G = lfcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return s94Var.J;
                    }
                    return i3;
                }
                return s94Var.J;
            case 8:
                t18 t18Var = (t18) obj;
                int size = (t18Var.u0.size() - 1) - i;
                p87 p87Var = t18Var.v0;
                if (p87Var == null || size < 0 || size >= p87Var.d.size() || (d = p87Var.d((u87) p87Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                q97 q97Var = (q97) obj;
                if (i < 0 || i >= q97Var.r.f.size() || (c = q97Var.c((u87Var2 = (u87) q97Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(u87Var2).i;
            case 10:
                ua7 ua7Var = (ua7) obj;
                ArrayList arrayList = ua7Var.N;
                u87 u87Var3 = (u87) arrayList.get((arrayList.size() - 1) - i);
                p87 j = ua7Var.j(u87Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(u87Var3).i;
            case 11:
                a98 a98Var = (a98) obj;
                if ((i < a98Var.c0 || i >= a98Var.d0) && (i < a98Var.e0 || i >= a98Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                ke8 ke8Var = (ke8) obj;
                if (ke8Var.M.d(i) != 1 && !ke8Var.Z && (ke8Var.K != null || !TextUtils.isEmpty(ke8Var.w))) {
                    int i12 = ke8Var.S;
                    byte b4 = ke8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = pl.M(2.0f);
                    }
                    return i12 + i8;
                }
                return ke8Var.N.J;
            case 13:
                a59 a59Var = (a59) obj;
                if (a59Var.e.d(i) != 0) {
                    return 1;
                }
                return a59Var.r;
            case 14:
                cec G2 = ((xi9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                s7a s7aVar = (s7a) obj;
                s94 s94Var2 = s7aVar.R1;
                lfc lfcVar2 = s7aVar.X1;
                if (lfcVar2 == null) {
                    return s94Var2.J;
                }
                cec G3 = lfcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return s94Var2.J;
                }
                return i5;
            case 16:
                v7a v7aVar = (v7a) obj;
                s94 s94Var3 = v7aVar.O1;
                lfc lfcVar3 = v7aVar.U1;
                if (lfcVar3 == null) {
                    return s94Var3.J;
                }
                cec G4 = lfcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return s94Var3.J;
                }
                return i6;
            case 17:
                ywa ywaVar = (ywa) obj;
                s94 s94Var4 = ywaVar.Y1;
                twa twaVar = ywaVar.b2;
                if (twaVar != null && i != 0) {
                    cec G5 = twaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return s94Var4.J;
                    }
                    return i7;
                }
                return s94Var4.J;
            default:
                nab nabVar = (nab) obj;
                if ((nabVar.M1 == null || !(nabVar.j1.e.get(i) instanceof Integer)) && i != nabVar.j1.h) {
                    return 1;
                }
                return nabVar.j1.d;
        }
    }
}
