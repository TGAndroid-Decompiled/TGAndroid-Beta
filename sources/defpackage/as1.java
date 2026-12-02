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
        t87 t87Var;
        o87 u7;
        int i3;
        l87 d;
        t87 t87Var2;
        o87 c;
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
                if (i < i9 || i >= ku1Var.L || (i2 = i - i9) < 0 || i2 >= ku1Var.G().size() || (u7 = bw1Var.u7((t87Var = (t87) bw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(t87Var).i;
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
                sc9 adapter = r44Var.i0.getAdapter();
                w34 w34Var = r44Var.k0;
                if (adapter == w34Var && w34Var.y.isEmpty()) {
                    return x34Var.J;
                }
                r44Var.o0.getClass();
                x34Var.z1();
                return x34Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((sw4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                h15 h15Var = (h15) obj;
                r94 r94Var = h15Var.Y1;
                lfc lfcVar = h15Var.P1;
                if (lfcVar != null && i != 0) {
                    cec G = lfcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return r94Var.J;
                    }
                    return i3;
                }
                return r94Var.J;
            case 8:
                t18 t18Var = (t18) obj;
                int size = (t18Var.u0.size() - 1) - i;
                o87 o87Var = t18Var.v0;
                if (o87Var == null || size < 0 || size >= o87Var.d.size() || (d = o87Var.d((t87) o87Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                p97 p97Var = (p97) obj;
                if (i < 0 || i >= p97Var.r.f.size() || (c = p97Var.c((t87Var2 = (t87) p97Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(t87Var2).i;
            case 10:
                ta7 ta7Var = (ta7) obj;
                ArrayList arrayList = ta7Var.N;
                t87 t87Var3 = (t87) arrayList.get((arrayList.size() - 1) - i);
                o87 j = ta7Var.j(t87Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(t87Var3).i;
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
                        i8 = ol.M(2.0f);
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
                r94 r94Var2 = s7aVar.R1;
                lfc lfcVar2 = s7aVar.X1;
                if (lfcVar2 == null) {
                    return r94Var2.J;
                }
                cec G3 = lfcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return r94Var2.J;
                }
                return i5;
            case 16:
                v7a v7aVar = (v7a) obj;
                r94 r94Var3 = v7aVar.O1;
                lfc lfcVar3 = v7aVar.U1;
                if (lfcVar3 == null) {
                    return r94Var3.J;
                }
                cec G4 = lfcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return r94Var3.J;
                }
                return i6;
            case 17:
                ywa ywaVar = (ywa) obj;
                r94 r94Var4 = ywaVar.Y1;
                twa twaVar = ywaVar.b2;
                if (twaVar != null && i != 0) {
                    cec G5 = twaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return r94Var4.J;
                    }
                    return i7;
                }
                return r94Var4.J;
            default:
                nab nabVar = (nab) obj;
                if ((nabVar.M1 == null || !(nabVar.j1.e.get(i) instanceof Integer)) && i != nabVar.j1.h) {
                    return 1;
                }
                return nabVar.j1.d;
        }
    }
}
