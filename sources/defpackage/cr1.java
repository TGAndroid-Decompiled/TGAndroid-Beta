package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class cr1 extends yo {
    public final byte c;
    public final Object d;

    public cr1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        y57 y57Var;
        t57 u7;
        int i3;
        q57 d;
        y57 y57Var2;
        t57 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        int i8 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                lt1 lt1Var = cv1Var.D0;
                int i9 = lt1Var.K;
                if (i < i9 || i >= lt1Var.L || (i2 = i - i9) < 0 || i2 >= lt1Var.G().size() || (u7 = cv1Var.u7((y57Var = (y57) cv1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(y57Var).i;
            case 1:
                r22 r22Var = (r22) obj;
                int i10 = r22Var.r;
                byte b2 = r22Var.x;
                if (i % b2 != b2 - 1) {
                    i8 = gl.M(5.0f);
                }
                return i10 + i8;
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if (i != chatAttachAlertPhotoLayout.H.n - 1 && ((!chatAttachAlertPhotoLayout.Q0 && !chatAttachAlertPhotoLayout.P0) || i != 0)) {
                    if (chatAttachAlertPhotoLayout.P0) {
                        i--;
                    }
                    int i11 = chatAttachAlertPhotoLayout.L0;
                    byte b3 = chatAttachAlertPhotoLayout.N0;
                    if (i % b3 != b3 - 1) {
                        i8 = gl.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.G.J;
            case 3:
                pw3 pw3Var = (pw3) obj;
                if (pw3Var.Y.c.E(i) == null) {
                    return pw3Var.J;
                }
                pw3Var.z1();
                return pw3Var.R.get(i);
            case 4:
                xw3 xw3Var = (xw3) obj;
                if (xw3Var.c.d(i) == 2) {
                    return 1;
                }
                return xw3Var.h;
            case 5:
                d24 d24Var = (d24) obj;
                x24 x24Var = d24Var.Y;
                if (i == 0) {
                    x24Var.o0.getClass();
                }
                r99 adapter = x24Var.i0.getAdapter();
                c24 c24Var = x24Var.k0;
                if (adapter == c24Var && c24Var.y.isEmpty()) {
                    return d24Var.J;
                }
                x24Var.o0.getClass();
                d24Var.z1();
                return d24Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((tu4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                vy4 vy4Var = (vy4) obj;
                z74 z74Var = vy4Var.c2;
                ccc cccVar = vy4Var.T1;
                if (cccVar != null && i != 0) {
                    tac G = cccVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return z74Var.J;
                    }
                    return i3;
                }
                return z74Var.J;
            case 8:
                ry7 ry7Var = (ry7) obj;
                int size = (ry7Var.u0.size() - 1) - i;
                t57 t57Var = ry7Var.v0;
                if (t57Var == null || size < 0 || size >= t57Var.d.size() || (d = t57Var.d((y57) t57Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                t67 t67Var = (t67) obj;
                if (i < 0 || i >= t67Var.r.f.size() || (c = t67Var.c((y57Var2 = (y57) t67Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(y57Var2).i;
            case 10:
                x77 x77Var = (x77) obj;
                ArrayList arrayList = x77Var.N;
                y57 y57Var3 = (y57) arrayList.get((arrayList.size() - 1) - i);
                t57 j = x77Var.j(y57Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(y57Var3).i;
            case 11:
                z58 z58Var = (z58) obj;
                if ((i < z58Var.c0 || i >= z58Var.d0) && (i < z58Var.e0 || i >= z58Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                jb8 jb8Var = (jb8) obj;
                if (jb8Var.M.d(i) != 1 && !jb8Var.Z && (jb8Var.K != null || !TextUtils.isEmpty(jb8Var.w))) {
                    int i12 = jb8Var.S;
                    byte b4 = jb8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = gl.M(2.0f);
                    }
                    return i12 + i8;
                }
                return jb8Var.N.J;
            case 13:
                x19 x19Var = (x19) obj;
                if (x19Var.e.d(i) != 0) {
                    return 1;
                }
                return x19Var.r;
            case 14:
                tac G2 = ((wf9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                s4a s4aVar = (s4a) obj;
                z74 z74Var2 = s4aVar.V1;
                ccc cccVar2 = s4aVar.b2;
                if (cccVar2 == null) {
                    return z74Var2.J;
                }
                tac G3 = cccVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return z74Var2.J;
                }
                return i5;
            case 16:
                v4a v4aVar = (v4a) obj;
                z74 z74Var3 = v4aVar.S1;
                ccc cccVar3 = v4aVar.Y1;
                if (cccVar3 == null) {
                    return z74Var3.J;
                }
                tac G4 = cccVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return z74Var3.J;
                }
                return i6;
            case 17:
                sta staVar = (sta) obj;
                z74 z74Var4 = staVar.c2;
                nta ntaVar = staVar.f2;
                if (ntaVar != null && i != 0) {
                    tac G5 = ntaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return z74Var4.J;
                    }
                    return i7;
                }
                return z74Var4.J;
            default:
                i7b i7bVar = (i7b) obj;
                if ((i7bVar.Q1 == null || !(i7bVar.n1.e.get(i) instanceof Integer)) && i != i7bVar.n1.h) {
                    return 1;
                }
                return i7bVar.n1.d;
        }
    }
}
