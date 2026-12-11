package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class js1 extends xp {
    public final byte c;
    public final Object d;

    public js1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        ca7 ca7Var;
        x97 v7;
        int i3;
        u97 d;
        ca7 ca7Var2;
        x97 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj;
                qu1 qu1Var = hw1Var.D0;
                int i9 = qu1Var.K;
                if (i < i9 || i >= qu1Var.L || (i2 = i - i9) < 0 || i2 >= qu1Var.G().size() || (v7 = hw1Var.v7((ca7Var = (ca7) hw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return v7.d(ca7Var).i;
            case 1:
                z32 z32Var = (z32) obj;
                int i10 = z32Var.K;
                byte b2 = z32Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = am.M(5.0f);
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
                        i8 = am.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                sy3 sy3Var = (sy3) obj;
                if (sy3Var.Y.c.E(i) == null) {
                    return sy3Var.J;
                }
                sy3Var.z1();
                return sy3Var.R.get(i);
            case 4:
                zy3 zy3Var = (zy3) obj;
                if (zy3Var.c.d(i) == 2) {
                    return 1;
                }
                return zy3Var.h;
            case 5:
                e44 e44Var = (e44) obj;
                y44 y44Var = e44Var.Y;
                if (i == 0) {
                    y44Var.o0.getClass();
                }
                df9 adapter = y44Var.i0.getAdapter();
                d44 d44Var = y44Var.k0;
                if (adapter == d44Var && d44Var.y.isEmpty()) {
                    return e44Var.J;
                }
                y44Var.o0.getClass();
                e44Var.z1();
                return e44Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((kx4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                a35 a35Var = (a35) obj;
                y94 y94Var = a35Var.Y1;
                rhc rhcVar = a35Var.P1;
                if (rhcVar != null && i != 0) {
                    ggc G = rhcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return y94Var.J;
                    }
                    return i3;
                }
                return y94Var.J;
            case 8:
                c48 c48Var = (c48) obj;
                int size = (c48Var.u0.size() - 1) - i;
                x97 x97Var = c48Var.v0;
                if (x97Var == null || size < 0 || size >= x97Var.d.size() || (d = x97Var.d((ca7) x97Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                ya7 ya7Var = (ya7) obj;
                if (i < 0 || i >= ya7Var.r.f.size() || (c = ya7Var.c((ca7Var2 = (ca7) ya7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(ca7Var2).i;
            case 10:
                dc7 dc7Var = (dc7) obj;
                ArrayList arrayList = dc7Var.N;
                ca7 ca7Var3 = (ca7) arrayList.get((arrayList.size() - 1) - i);
                x97 j = dc7Var.j(ca7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(ca7Var3).i;
            case 11:
                lb8 lb8Var = (lb8) obj;
                if ((i < lb8Var.c0 || i >= lb8Var.d0) && (i < lb8Var.e0 || i >= lb8Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                vg8 vg8Var = (vg8) obj;
                if (vg8Var.M.d(i) != 1 && !vg8Var.Z && (vg8Var.K != null || !TextUtils.isEmpty(vg8Var.w))) {
                    int i12 = vg8Var.S;
                    byte b4 = vg8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = am.M(2.0f);
                    }
                    return i12 + i8;
                }
                return vg8Var.N.J;
            case 13:
                o79 o79Var = (o79) obj;
                if (o79Var.e.d(i) != 0) {
                    return 1;
                }
                return o79Var.r;
            case 14:
                ggc G2 = ((al9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                x9a x9aVar = (x9a) obj;
                y94 y94Var2 = x9aVar.R1;
                rhc rhcVar2 = x9aVar.X1;
                if (rhcVar2 == null) {
                    return y94Var2.J;
                }
                ggc G3 = rhcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return y94Var2.J;
                }
                return i5;
            case 16:
                aaa aaaVar = (aaa) obj;
                y94 y94Var3 = aaaVar.O1;
                rhc rhcVar3 = aaaVar.U1;
                if (rhcVar3 == null) {
                    return y94Var3.J;
                }
                ggc G4 = rhcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return y94Var3.J;
                }
                return i6;
            case 17:
                kza kzaVar = (kza) obj;
                y94 y94Var4 = kzaVar.Y1;
                fza fzaVar = kzaVar.b2;
                if (fzaVar != null && i != 0) {
                    ggc G5 = fzaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return y94Var4.J;
                    }
                    return i7;
                }
                return y94Var4.J;
            default:
                adb adbVar = (adb) obj;
                if ((adbVar.M1 == null || !(adbVar.j1.e.get(i) instanceof Integer)) && i != adbVar.j1.h) {
                    return 1;
                }
                return adbVar.j1.d;
        }
    }
}
