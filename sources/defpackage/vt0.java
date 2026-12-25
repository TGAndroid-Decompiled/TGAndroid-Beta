package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class vt0 extends zq {
    public final byte c;
    public final Object d;

    public vt0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        qh7 qh7Var;
        lh7 A7;
        int i3;
        ih7 e;
        qh7 qh7Var2;
        lh7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.c;
        int i9 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((cu0) obj).n.getClass();
                return 1;
            case 1:
                wx1 wx1Var = (wx1) obj;
                ew1 ew1Var = wx1Var.H0;
                int i10 = ew1Var.N;
                if (i < i10 || i >= ew1Var.O || (i2 = i - i10) < 0 || i2 >= ew1Var.G().size() || (A7 = wx1Var.A7((qh7Var = (qh7) wx1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return A7.e(qh7Var).i;
            case 2:
                w52 w52Var = (w52) obj;
                int i11 = w52Var.N;
                byte b2 = w52Var.Q;
                if (i % b2 != b2 - 1) {
                    i9 = cn.M(5.0f);
                }
                return i11 + i9;
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d != 2 && d != 7 && d != 8) {
                    return 1;
                }
                return chatAttachAlertPhotoLayout.U.J;
            case 4:
                j34 j34Var = (j34) obj;
                if (j34Var.Y.c.E(i) == null) {
                    return j34Var.J;
                }
                j34Var.z1();
                return j34Var.R.get(i);
            case 5:
                q34 q34Var = (q34) obj;
                if (q34Var.c.d(i) == 2) {
                    return 1;
                }
                return q34Var.h;
            case 6:
                t84 t84Var = (t84) obj;
                n94 n94Var = t84Var.Y;
                if (i == 0) {
                    n94Var.r0.getClass();
                }
                zn9 adapter = n94Var.l0.getAdapter();
                s84 s84Var = n94Var.n0;
                if (adapter == s84Var && s84Var.y.isEmpty()) {
                    return t84Var.J;
                }
                n94Var.r0.getClass();
                t84Var.z1();
                return t84Var.R.get(i);
            case 7:
                if (i == 0 || i == 1 || i == ((g35) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 8:
                b95 b95Var = (b95) obj;
                bf4 bf4Var = b95Var.b2;
                jtc jtcVar = b95Var.S1;
                if (jtcVar != null && i != 0) {
                    yrc G = jtcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return bf4Var.J;
                    }
                    return i3;
                }
                return bf4Var.J;
            case 9:
                pc8 pc8Var = (pc8) obj;
                int size = (pc8Var.x0.size() - 1) - i;
                lh7 lh7Var = pc8Var.y0;
                if (lh7Var == null || size < 0 || size >= lh7Var.d.size() || (e = lh7Var.e((qh7) lh7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 10:
                mi7 mi7Var = (mi7) obj;
                if (i < 0 || i >= mi7Var.r.f.size() || (c = mi7Var.c((qh7Var2 = (qh7) mi7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(qh7Var2).i;
            case 11:
                qj7 qj7Var = (qj7) obj;
                ArrayList arrayList = qj7Var.Q;
                qh7 qh7Var3 = (qh7) arrayList.get((arrayList.size() - 1) - i);
                lh7 j = qj7Var.j(qh7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.e(qh7Var3).i;
            case 12:
                vj8 vj8Var = (vj8) obj;
                if ((i < vj8Var.f0 || i >= vj8Var.g0) && (i < vj8Var.h0 || i >= vj8Var.i0)) {
                    return 3;
                }
                return 1;
            case 13:
                gp8 gp8Var = (gp8) obj;
                if (gp8Var.P.d(i) != 1 && !gp8Var.c0 && (gp8Var.N != null || !TextUtils.isEmpty(gp8Var.w))) {
                    int i12 = gp8Var.V;
                    byte b3 = gp8Var.k0;
                    if (i % b3 != b3 - 1) {
                        i9 = cn.M(2.0f);
                    }
                    return i12 + i9;
                }
                return gp8Var.Q.J;
            case 14:
                lg9 lg9Var = (lg9) obj;
                if (lg9Var.e.d(i) != 0) {
                    return 1;
                }
                return lg9Var.r;
            case 15:
                yrc G2 = ((yt9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 16:
                sja sjaVar = (sja) obj;
                bf4 bf4Var2 = sjaVar.U1;
                jtc jtcVar2 = sjaVar.a2;
                if (jtcVar2 == null) {
                    return bf4Var2.J;
                }
                yrc G3 = jtcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return bf4Var2.J;
                }
                return i5;
            case 17:
                vja vjaVar = (vja) obj;
                bf4 bf4Var3 = vjaVar.R1;
                jtc jtcVar3 = vjaVar.X1;
                if (jtcVar3 == null) {
                    return bf4Var3.J;
                }
                yrc G4 = jtcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return bf4Var3.J;
                }
                return i6;
            case 18:
                q9b q9bVar = (q9b) obj;
                bf4 bf4Var4 = q9bVar.b2;
                l9b l9bVar = q9bVar.e2;
                if (l9bVar != null && i != 0) {
                    yrc G5 = l9bVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return bf4Var4.J;
                    }
                    return i7;
                }
                return bf4Var4.J;
            case 19:
                jnb jnbVar = (jnb) obj;
                if ((jnbVar.P1 == null || !(jnbVar.m1.e.get(i) instanceof Integer)) && i != jnbVar.m1.h) {
                    return 1;
                }
                return jnbVar.m1.d;
            default:
                yrc G6 = ((vtc) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
