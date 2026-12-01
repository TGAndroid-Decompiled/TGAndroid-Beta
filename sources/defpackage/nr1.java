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
        u77 t7;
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
                if (i < i9 || i >= xt1Var.L || (i2 = i - i9) < 0 || i2 >= xt1Var.G().size() || (t7 = ov1Var.t7((z77Var = (z77) ov1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return t7.d(z77Var).i;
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
                yb9 adapter = w34Var.i0.getAdapter();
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
                lec lecVar = m05Var.P1;
                if (lecVar != null && i != 0) {
                    cdc G = lecVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return w84Var.J;
                    }
                    return i3;
                }
                return w84Var.J;
            case 8:
                z08 z08Var = (z08) obj;
                int size = (z08Var.u0.size() - 1) - i;
                u77 u77Var = z08Var.v0;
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
                g88 g88Var = (g88) obj;
                if ((i < g88Var.c0 || i >= g88Var.d0) && (i < g88Var.e0 || i >= g88Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                qd8 qd8Var = (qd8) obj;
                if (qd8Var.M.d(i) != 1 && !qd8Var.Z && (qd8Var.K != null || !TextUtils.isEmpty(qd8Var.w))) {
                    int i12 = qd8Var.S;
                    byte b4 = qd8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = gl.M(2.0f);
                    }
                    return i12 + i8;
                }
                return qd8Var.N.J;
            case 13:
                e49 e49Var = (e49) obj;
                if (e49Var.e.d(i) != 0) {
                    return 1;
                }
                return e49Var.r;
            case 14:
                cdc G2 = ((ei9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                z6a z6aVar = (z6a) obj;
                w84 w84Var2 = z6aVar.R1;
                lec lecVar2 = z6aVar.X1;
                if (lecVar2 == null) {
                    return w84Var2.J;
                }
                cdc G3 = lecVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return w84Var2.J;
                }
                return i5;
            case 16:
                c7a c7aVar = (c7a) obj;
                w84 w84Var3 = c7aVar.O1;
                lec lecVar3 = c7aVar.U1;
                if (lecVar3 == null) {
                    return w84Var3.J;
                }
                cdc G4 = lecVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return w84Var3.J;
                }
                return i6;
            case 17:
                bwa bwaVar = (bwa) obj;
                w84 w84Var4 = bwaVar.Y1;
                wva wvaVar = bwaVar.b2;
                if (wvaVar != null && i != 0) {
                    cdc G5 = wvaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return w84Var4.J;
                    }
                    return i7;
                }
                return w84Var4.J;
            default:
                q9b q9bVar = (q9b) obj;
                if ((q9bVar.M1 == null || !(q9bVar.j1.e.get(i) instanceof Integer)) && i != q9bVar.j1.h) {
                    return 1;
                }
                return q9bVar.j1.d;
        }
    }
}
