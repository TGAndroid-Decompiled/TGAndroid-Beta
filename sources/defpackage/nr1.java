package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class nr1 extends xo {
    public final byte c;
    public final Object d;

    public nr1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        z77 z77Var;
        u77 u7;
        int i3;
        r77 d;
        z77 z77Var2;
        u77 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                xt1 xt1Var = ov1Var.D0;
                int i9 = xt1Var.K;
                if (i < i9 || i >= xt1Var.L || (i2 = i - i9) < 0 || i2 >= xt1Var.G().size() || (u7 = ov1Var.u7((z77Var = (z77) ov1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(z77Var).i;
            case 1:
                h32 h32Var = (h32) obj;
                int i10 = h32Var.K;
                byte b2 = h32Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = gl.M(5.0f);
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
                        i8 = gl.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                qx3 qx3Var = (qx3) obj;
                if (qx3Var.Y.c.E(i) == null) {
                    return qx3Var.J;
                }
                qx3Var.z1();
                return qx3Var.R.get(i);
            case 4:
                xx3 xx3Var = (xx3) obj;
                if (xx3Var.c.d(i) == 2) {
                    return 1;
                }
                return xx3Var.h;
            case 5:
                c34 c34Var = (c34) obj;
                w34 w34Var = c34Var.Y;
                if (i == 0) {
                    w34Var.o0.getClass();
                }
                cc9 adapter = w34Var.i0.getAdapter();
                b34 b34Var = w34Var.k0;
                if (adapter == b34Var && b34Var.y.isEmpty()) {
                    return c34Var.J;
                }
                w34Var.o0.getClass();
                c34Var.z1();
                return c34Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((yv4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                m05 m05Var = (m05) obj;
                w84 w84Var = m05Var.Y1;
                qec qecVar = m05Var.P1;
                if (qecVar != null && i != 0) {
                    hdc G = qecVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return w84Var.J;
                    }
                    return i3;
                }
                return w84Var.J;
            case 8:
                d18 d18Var = (d18) obj;
                int size = (d18Var.u0.size() - 1) - i;
                u77 u77Var = d18Var.v0;
                if (u77Var == null || size < 0 || size >= u77Var.d.size() || (d = u77Var.d((z77) u77Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                v87 v87Var = (v87) obj;
                if (i < 0 || i >= v87Var.r.f.size() || (c = v87Var.c((z77Var2 = (z77) v87Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(z77Var2).i;
            case 10:
                z97 z97Var = (z97) obj;
                ArrayList arrayList = z97Var.N;
                z77 z77Var3 = (z77) arrayList.get((arrayList.size() - 1) - i);
                u77 j = z97Var.j(z77Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(z77Var3).i;
            case 11:
                k88 k88Var = (k88) obj;
                if ((i < k88Var.c0 || i >= k88Var.d0) && (i < k88Var.e0 || i >= k88Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                ud8 ud8Var = (ud8) obj;
                if (ud8Var.M.d(i) != 1 && !ud8Var.Z && (ud8Var.K != null || !TextUtils.isEmpty(ud8Var.w))) {
                    int i12 = ud8Var.S;
                    byte b4 = ud8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = gl.M(2.0f);
                    }
                    return i12 + i8;
                }
                return ud8Var.N.J;
            case 13:
                j49 j49Var = (j49) obj;
                if (j49Var.e.d(i) != 0) {
                    return 1;
                }
                return j49Var.r;
            case 14:
                hdc G2 = ((hi9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                d7a d7aVar = (d7a) obj;
                w84 w84Var2 = d7aVar.R1;
                qec qecVar2 = d7aVar.X1;
                if (qecVar2 == null) {
                    return w84Var2.J;
                }
                hdc G3 = qecVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return w84Var2.J;
                }
                return i5;
            case 16:
                g7a g7aVar = (g7a) obj;
                w84 w84Var3 = g7aVar.O1;
                qec qecVar3 = g7aVar.U1;
                if (qecVar3 == null) {
                    return w84Var3.J;
                }
                hdc G4 = qecVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return w84Var3.J;
                }
                return i6;
            case 17:
                fwa fwaVar = (fwa) obj;
                w84 w84Var4 = fwaVar.Y1;
                awa awaVar = fwaVar.b2;
                if (awaVar != null && i != 0) {
                    hdc G5 = awaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return w84Var4.J;
                    }
                    return i7;
                }
                return w84Var4.J;
            default:
                u9b u9bVar = (u9b) obj;
                if ((u9bVar.M1 == null || !(u9bVar.j1.e.get(i) instanceof Integer)) && i != u9bVar.j1.h) {
                    return 1;
                }
                return u9bVar.j1.d;
        }
    }
}
