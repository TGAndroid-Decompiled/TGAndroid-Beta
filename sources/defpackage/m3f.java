package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class m3f implements gi6 {
    public final boolean[] a;
    public final boolean b;
    public final dc7 c;
    public final String d;
    public final int[] e;
    public final String f;
    public final boolean g;
    public final xma h;
    public final qz6 i;
    public final boolean j;
    public final x3f k;

    public m3f(x3f x3fVar, boolean[] zArr, boolean z, dc7 dc7Var, String str, int[] iArr, String str2, boolean z2, xma xmaVar, qz6 qz6Var, boolean z3) {
        this.k = x3fVar;
        this.a = zArr;
        this.b = z;
        this.c = dc7Var;
        this.d = str;
        this.e = iArr;
        this.f = str2;
        this.g = z2;
        this.h = xmaVar;
        this.i = qz6Var;
        this.j = z3;
    }

    @Override
    public final void a(ii6 ii6Var) {
        li6 li6Var;
        int i;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        dc7 dc7Var = this.c;
        if (!this.a[0] && this.b) {
            try {
                li6Var = mi6.k(ii6Var, yle.i2, dc7Var.q1());
            } catch (Exception e) {
                ug4.g(e, true);
                li6Var = null;
            }
            x3f x3fVar = this.k;
            x3fVar.N.put(this.d, ii6Var);
            int[] iArr = this.e;
            if (li6Var != null && iArr[0] == li6Var.c && li6Var.d <= iArr[1] && dc7Var.k.translatedUntranslatedStart >= 0) {
                ex7.f(x3fVar.currentAccount).k(ex7.P1, dc7Var);
                return;
            }
            int i3 = -1;
            if (li6Var == null) {
                i = -1;
            } else {
                i = li6Var.c;
            }
            iArr[0] = i;
            if (li6Var != null) {
                i3 = li6Var.d;
            }
            iArr[1] = i3;
            if (li6Var == null) {
                TLRPC.TL_textWithEntities tL_textWithEntities2 = ii6Var.a;
                i2 = ii6Var.b;
                tL_textWithEntities = tL_textWithEntities2;
            } else {
                tL_textWithEntities = li6Var.a;
                i2 = li6Var.b;
            }
            x3fVar.a(this.c, false, tL_textWithEntities, Math.max(0, i2), this.f, this.g, false);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (this.a[0]) {
            return;
        }
        this.h.run();
        x3f x3fVar = this.k;
        HashMap hashMap = x3fVar.N;
        String str = this.d;
        hashMap.remove(str);
        if (tL_textWithEntities != null && this.b) {
            x3fVar.O.add(str);
        }
        if (tL_textWithEntities == null) {
            this.i.run();
            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
            return;
        }
        x3fVar.a(this.c, this.j, tL_textWithEntities, -1, this.f, this.g, true);
    }
}
