package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class is1 extends yp {
    public final byte c;
    public final Object d;

    public is1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        bb7 bb7Var;
        wa7 r7;
        int i3;
        ta7 d;
        bb7 bb7Var2;
        wa7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                pu1 pu1Var = gw1Var.D0;
                int i9 = pu1Var.K;
                if (i < i9 || i >= pu1Var.L || (i2 = i - i9) < 0 || i2 >= pu1Var.G().size() || (r7 = gw1Var.r7((bb7Var = (bb7) gw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return r7.d(bb7Var).i;
            case 1:
                z32 z32Var = (z32) obj;
                int i10 = z32Var.K;
                byte b2 = z32Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = bm.M(5.0f);
                }
                return i10 + i8;
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d2 = chatAttachAlertPhotoLayout.S.d(i);
                if (d2 != 2 && d2 != 7 && d2 != 8) {
                    return 1;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                jz3 jz3Var = (jz3) obj;
                if (jz3Var.Y.c.E(i) == null) {
                    return jz3Var.J;
                }
                jz3Var.z1();
                return jz3Var.R.get(i);
            case 4:
                qz3 qz3Var = (qz3) obj;
                if (qz3Var.c.d(i) == 2) {
                    return 1;
                }
                return qz3Var.h;
            case 5:
                v44 v44Var = (v44) obj;
                p54 p54Var = v44Var.Y;
                if (i == 0) {
                    p54Var.o0.getClass();
                }
                jg9 adapter = p54Var.i0.getAdapter();
                u44 u44Var = p54Var.k0;
                if (adapter == u44Var && u44Var.y.isEmpty()) {
                    return v44Var.J;
                }
                p54Var.o0.getClass();
                v44Var.z1();
                return v44Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((by4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                q35 q35Var = (q35) obj;
                pa4 pa4Var = q35Var.Y1;
                tjc tjcVar = q35Var.P1;
                if (tjcVar != null && i != 0) {
                    iic G = tjcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return pa4Var.J;
                    }
                    return i3;
                }
                return pa4Var.J;
            case 8:
                j58 j58Var = (j58) obj;
                int size = (j58Var.u0.size() - 1) - i;
                wa7 wa7Var = j58Var.v0;
                if (wa7Var == null || size < 0 || size >= wa7Var.d.size() || (d = wa7Var.d((bb7) wa7Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                xb7 xb7Var = (xb7) obj;
                if (i < 0 || i >= xb7Var.r.f.size() || (c = xb7Var.c((bb7Var2 = (bb7) xb7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(bb7Var2).i;
            case 10:
                cd7 cd7Var = (cd7) obj;
                ArrayList arrayList = cd7Var.N;
                bb7 bb7Var3 = (bb7) arrayList.get((arrayList.size() - 1) - i);
                wa7 j = cd7Var.j(bb7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(bb7Var3).i;
            case 11:
                rc8 rc8Var = (rc8) obj;
                if ((i < rc8Var.c0 || i >= rc8Var.d0) && (i < rc8Var.e0 || i >= rc8Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                ai8 ai8Var = (ai8) obj;
                if (ai8Var.M.d(i) != 1 && !ai8Var.Z && (ai8Var.K != null || !TextUtils.isEmpty(ai8Var.w))) {
                    int i11 = ai8Var.S;
                    byte b3 = ai8Var.h0;
                    if (i % b3 != b3 - 1) {
                        i8 = bm.M(2.0f);
                    }
                    return i11 + i8;
                }
                return ai8Var.N.J;
            case 13:
                u89 u89Var = (u89) obj;
                if (u89Var.e.d(i) != 0) {
                    return 1;
                }
                return u89Var.r;
            case 14:
                iic G2 = ((hm9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                gba gbaVar = (gba) obj;
                pa4 pa4Var2 = gbaVar.R1;
                tjc tjcVar2 = gbaVar.X1;
                if (tjcVar2 == null) {
                    return pa4Var2.J;
                }
                iic G3 = tjcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return pa4Var2.J;
                }
                return i5;
            case 16:
                jba jbaVar = (jba) obj;
                pa4 pa4Var3 = jbaVar.O1;
                tjc tjcVar3 = jbaVar.U1;
                if (tjcVar3 == null) {
                    return pa4Var3.J;
                }
                iic G4 = tjcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return pa4Var3.J;
                }
                return i6;
            case 17:
                y0b y0bVar = (y0b) obj;
                pa4 pa4Var4 = y0bVar.Y1;
                t0b t0bVar = y0bVar.b2;
                if (t0bVar != null && i != 0) {
                    iic G5 = t0bVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return pa4Var4.J;
                    }
                    return i7;
                }
                return pa4Var4.J;
            default:
                qeb qebVar = (qeb) obj;
                if ((qebVar.M1 == null || !(qebVar.j1.e.get(i) instanceof Integer)) && i != qebVar.j1.h) {
                    return 1;
                }
                return qebVar.j1.d;
        }
    }
}
