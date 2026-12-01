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
        a87 a87Var;
        v77 t7;
        int i3;
        s77 d;
        a87 a87Var2;
        v77 c;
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
                if (i < i9 || i >= xt1Var.L || (i2 = i - i9) < 0 || i2 >= xt1Var.G().size() || (t7 = ov1Var.t7((a87Var = (a87) ov1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return t7.d(a87Var).i;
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
                rx3 rx3Var = (rx3) obj;
                if (rx3Var.Y.c.E(i) == null) {
                    return rx3Var.J;
                }
                rx3Var.z1();
                return rx3Var.R.get(i);
            case 4:
                yx3 yx3Var = (yx3) obj;
                if (yx3Var.c.d(i) == 2) {
                    return 1;
                }
                return yx3Var.h;
            case 5:
                d34 d34Var = (d34) obj;
                x34 x34Var = d34Var.Y;
                if (i == 0) {
                    x34Var.o0.getClass();
                }
                bc9 adapter = x34Var.i0.getAdapter();
                c34 c34Var = x34Var.k0;
                if (adapter == c34Var && c34Var.y.isEmpty()) {
                    return d34Var.J;
                }
                x34Var.o0.getClass();
                d34Var.z1();
                return d34Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((zv4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                n05 n05Var = (n05) obj;
                x84 x84Var = n05Var.Y1;
                oec oecVar = n05Var.P1;
                if (oecVar != null && i != 0) {
                    fdc G = oecVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return x84Var.J;
                    }
                    return i3;
                }
                return x84Var.J;
            case 8:
                c18 c18Var = (c18) obj;
                int size = (c18Var.u0.size() - 1) - i;
                v77 v77Var = c18Var.v0;
                if (v77Var == null || size < 0 || size >= v77Var.d.size() || (d = v77Var.d((a87) v77Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                w87 w87Var = (w87) obj;
                if (i < 0 || i >= w87Var.r.f.size() || (c = w87Var.c((a87Var2 = (a87) w87Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(a87Var2).i;
            case 10:
                aa7 aa7Var = (aa7) obj;
                ArrayList arrayList = aa7Var.N;
                a87 a87Var3 = (a87) arrayList.get((arrayList.size() - 1) - i);
                v77 j = aa7Var.j(a87Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(a87Var3).i;
            case 11:
                j88 j88Var = (j88) obj;
                if ((i < j88Var.c0 || i >= j88Var.d0) && (i < j88Var.e0 || i >= j88Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                td8 td8Var = (td8) obj;
                if (td8Var.M.d(i) != 1 && !td8Var.Z && (td8Var.K != null || !TextUtils.isEmpty(td8Var.w))) {
                    int i12 = td8Var.S;
                    byte b4 = td8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = gl.M(2.0f);
                    }
                    return i12 + i8;
                }
                return td8Var.N.J;
            case 13:
                h49 h49Var = (h49) obj;
                if (h49Var.e.d(i) != 0) {
                    return 1;
                }
                return h49Var.r;
            case 14:
                fdc G2 = ((hi9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                c7a c7aVar = (c7a) obj;
                x84 x84Var2 = c7aVar.R1;
                oec oecVar2 = c7aVar.X1;
                if (oecVar2 == null) {
                    return x84Var2.J;
                }
                fdc G3 = oecVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return x84Var2.J;
                }
                return i5;
            case 16:
                f7a f7aVar = (f7a) obj;
                x84 x84Var3 = f7aVar.O1;
                oec oecVar3 = f7aVar.U1;
                if (oecVar3 == null) {
                    return x84Var3.J;
                }
                fdc G4 = oecVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return x84Var3.J;
                }
                return i6;
            case 17:
                ewa ewaVar = (ewa) obj;
                x84 x84Var4 = ewaVar.Y1;
                zva zvaVar = ewaVar.b2;
                if (zvaVar != null && i != 0) {
                    fdc G5 = zvaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return x84Var4.J;
                    }
                    return i7;
                }
                return x84Var4.J;
            default:
                t9b t9bVar = (t9b) obj;
                if ((t9bVar.M1 == null || !(t9bVar.j1.e.get(i) instanceof Integer)) && i != t9bVar.j1.h) {
                    return 1;
                }
                return t9bVar.j1.d;
        }
    }
}
