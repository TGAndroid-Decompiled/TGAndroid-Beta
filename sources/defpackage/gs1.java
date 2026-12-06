package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class gs1 extends qp {
    public final byte c;
    public final Object d;

    public gs1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        k97 k97Var;
        f97 u7;
        int i3;
        c97 d;
        k97 k97Var2;
        f97 c;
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
                if (i < i9 || i >= pu1Var.L || (i2 = i - i9) < 0 || i2 >= pu1Var.G().size() || (u7 = gw1Var.u7((k97Var = (k97) gw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return u7.d(k97Var).i;
            case 1:
                z32 z32Var = (z32) obj;
                int i10 = z32Var.K;
                byte b2 = z32Var.N;
                if (i % b2 != b2 - 1) {
                    i8 = ul.M(5.0f);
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
                        i8 = ul.M(2.0f);
                    }
                    return i11 + i8;
                }
                return chatAttachAlertPhotoLayout.R.J;
            case 3:
                qy3 qy3Var = (qy3) obj;
                if (qy3Var.Y.c.E(i) == null) {
                    return qy3Var.J;
                }
                qy3Var.z1();
                return qy3Var.R.get(i);
            case 4:
                xy3 xy3Var = (xy3) obj;
                if (xy3Var.c.d(i) == 2) {
                    return 1;
                }
                return xy3Var.h;
            case 5:
                c44 c44Var = (c44) obj;
                w44 w44Var = c44Var.Y;
                if (i == 0) {
                    w44Var.o0.getClass();
                }
                ie9 adapter = w44Var.i0.getAdapter();
                b44 b44Var = w44Var.k0;
                if (adapter == b44Var && b44Var.y.isEmpty()) {
                    return c44Var.J;
                }
                w44Var.o0.getClass();
                c44Var.z1();
                return c44Var.R.get(i);
            case 6:
                if (i == 0 || i == 1 || i == ((hx4) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 7:
                w15 w15Var = (w15) obj;
                v94 v94Var = w15Var.Y1;
                hhc hhcVar = w15Var.P1;
                if (hhcVar != null && i != 0) {
                    yfc G = hhcVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return v94Var.J;
                    }
                    return i3;
                }
                return v94Var.J;
            case 8:
                h38 h38Var = (h38) obj;
                int size = (h38Var.u0.size() - 1) - i;
                f97 f97Var = h38Var.v0;
                if (f97Var == null || size < 0 || size >= f97Var.d.size() || (d = f97Var.d((k97) f97Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                ga7 ga7Var = (ga7) obj;
                if (i < 0 || i >= ga7Var.r.f.size() || (c = ga7Var.c((k97Var2 = (k97) ga7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(k97Var2).i;
            case 10:
                kb7 kb7Var = (kb7) obj;
                ArrayList arrayList = kb7Var.N;
                k97 k97Var3 = (k97) arrayList.get((arrayList.size() - 1) - i);
                f97 j = kb7Var.j(k97Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(k97Var3).i;
            case 11:
                pa8 pa8Var = (pa8) obj;
                if ((i < pa8Var.c0 || i >= pa8Var.d0) && (i < pa8Var.e0 || i >= pa8Var.f0)) {
                    return 3;
                }
                return 1;
            case 12:
                zf8 zf8Var = (zf8) obj;
                if (zf8Var.M.d(i) != 1 && !zf8Var.Z && (zf8Var.K != null || !TextUtils.isEmpty(zf8Var.w))) {
                    int i12 = zf8Var.S;
                    byte b4 = zf8Var.h0;
                    if (i % b4 != b4 - 1) {
                        i8 = ul.M(2.0f);
                    }
                    return i12 + i8;
                }
                return zf8Var.N.J;
            case 13:
                s69 s69Var = (s69) obj;
                if (s69Var.e.d(i) != 0) {
                    return 1;
                }
                return s69Var.r;
            case 14:
                yfc G2 = ((ok9) obj).Z1.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                k9a k9aVar = (k9a) obj;
                v94 v94Var2 = k9aVar.R1;
                hhc hhcVar2 = k9aVar.X1;
                if (hhcVar2 == null) {
                    return v94Var2.J;
                }
                yfc G3 = hhcVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return v94Var2.J;
                }
                return i5;
            case 16:
                n9a n9aVar = (n9a) obj;
                v94 v94Var3 = n9aVar.O1;
                hhc hhcVar3 = n9aVar.U1;
                if (hhcVar3 == null) {
                    return v94Var3.J;
                }
                yfc G4 = hhcVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return v94Var3.J;
                }
                return i6;
            case 17:
                vya vyaVar = (vya) obj;
                v94 v94Var4 = vyaVar.Y1;
                qya qyaVar = vyaVar.b2;
                if (qyaVar != null && i != 0) {
                    yfc G5 = qyaVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return v94Var4.J;
                    }
                    return i7;
                }
                return v94Var4.J;
            default:
                icb icbVar = (icb) obj;
                if ((icbVar.M1 == null || !(icbVar.j1.e.get(i) instanceof Integer)) && i != icbVar.j1.h) {
                    return 1;
                }
                return icbVar.j1.d;
        }
    }
}
