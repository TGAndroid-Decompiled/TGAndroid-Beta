package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ls1 extends xp {
    public final byte c;
    public final Object d;

    public ls1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        pa7 pa7Var;
        ka7 u7;
        int i3;
        ha7 d;
        pa7 pa7Var2;
        ka7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj;
                tu1 tu1Var = kw1Var.D0;
                int i9 = tu1Var.K;
                if (i < i9 || i >= tu1Var.L || (i2 = i - i9) < 0 || i2 >= tu1Var.G().size() || (u7 = kw1Var.u7((pa7Var = (pa7) kw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(pa7Var).i;
            case 1:
                d42 d42Var = (d42) obj;
                int i10 = d42Var.K;
                byte b2 = d42Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = bm.M(5.0f);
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
                        i8 = bm.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                uy3 uy3Var = (uy3) obj;
                if (uy3Var.Y.c.E(i) == null) {
                    return uy3Var.J;
                }
                uy3Var.z1();
                return uy3Var.R.get(i);
            case 4:
                bz3 bz3Var = (bz3) obj;
                if (bz3Var.c.d(i) == 2) {
                    return 1;
                }
                return bz3Var.h;
            case 5:
                g44 g44Var = (g44) obj;
                a54 a54Var = g44Var.Y;
                if (i == 0) {
                    a54Var.o0.getClass();
                }
                mf9 adapter = a54Var.i0.getAdapter();
                f44 f44Var = a54Var.k0;
                if (adapter == f44Var && f44Var.y.isEmpty()) {
                    return g44Var.J;
                }
                a54Var.o0.getClass();
                g44Var.z1();
                return g44Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((mx4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                a35 a35Var = (a35) obj;
                z94 z94Var = a35Var.Y1;
                bic bicVar = a35Var.P1;
                if (bicVar != null && i != 0) {
                    sgc G = bicVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return z94Var.J;
                    }
                    return i3;
                }
                return z94Var.J;
            case 8:
                o48 o48Var = (o48) obj;
                int size = (o48Var.u0.size() - 1) - i;
                ka7 ka7Var = o48Var.v0;
                if (ka7Var == null || size < 0 || size >= ka7Var.d.size() || (d = ka7Var.d((pa7) ka7Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                lb7 lb7Var = (lb7) obj;
                if (i < 0 || i >= lb7Var.r.f.size() || (c = lb7Var.c((pa7Var2 = (pa7) lb7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(pa7Var2).i;
            case 10:
                pc7 pc7Var = (pc7) obj;
                ArrayList arrayList = pc7Var.N;
                pa7 pa7Var3 = (pa7) arrayList.get((arrayList.size() - 1) - i);
                ka7 j = pc7Var.j(pa7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(pa7Var3).i;
            case 11:
                ub8 ub8Var = (ub8) obj;
                if ((i < ub8Var.c0 || i >= ub8Var.d0) && (i < ub8Var.e0 || i >= ub8Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                eh8 eh8Var = (eh8) obj;
                if (eh8Var.M.d(i) != 1 && !eh8Var.Z && (eh8Var.K != null || !TextUtils.isEmpty(eh8Var.w))) {
                    int i12 = eh8Var.S;
                    byte b4 = eh8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = bm.M(2.0f);
                    }
                    return i12 + i8;
                }
                return eh8Var.N.J;
            case 13:
                y79 y79Var = (y79) obj;
                if (y79Var.e.d(i) != 0) {
                    return 1;
                }
                return y79Var.r;
            case 14:
                sgc G2 = ((il9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                faa faaVar = (faa) obj;
                z94 z94Var2 = faaVar.R1;
                bic bicVar2 = faaVar.X1;
                if (bicVar2 == null) {
                    return z94Var2.J;
                }
                sgc G3 = bicVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return z94Var2.J;
                }
                return i5;
            case 16:
                iaa iaaVar = (iaa) obj;
                z94 z94Var3 = iaaVar.O1;
                bic bicVar3 = iaaVar.U1;
                if (bicVar3 == null) {
                    return z94Var3.J;
                }
                sgc G4 = bicVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return z94Var3.J;
                }
                return i6;
            case 17:
                qza qzaVar = (qza) obj;
                z94 z94Var4 = qzaVar.Y1;
                lza lzaVar = qzaVar.b2;
                if (lzaVar != null && i != 0) {
                    sgc G5 = lzaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return z94Var4.J;
                    }
                    return i7;
                }
                return z94Var4.J;
            default:
                fdb fdbVar = (fdb) obj;
                if ((fdbVar.M1 == null || !(fdbVar.j1.e.get(i) instanceof Integer)) && i != fdbVar.j1.h) {
                    return 1;
                }
                return fdbVar.j1.d;
        }
    }
}
