package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ubf implements se6 {
    public final boolean[] a;
    public final boolean b;
    public final z77 c;
    public final String d;
    public final int[] e;
    public final String f;
    public final boolean g;
    public final mga h;
    public final ft6 i;
    public final boolean j;
    public final ecf k;

    public ubf(ecf ecfVar, boolean[] zArr, boolean z, z77 z77Var, String str, int[] iArr, String str2, boolean z2, mga mgaVar, ft6 ft6Var, boolean z3) {
        this.k = ecfVar;
        this.a = zArr;
        this.b = z;
        this.c = z77Var;
        this.d = str;
        this.e = iArr;
        this.f = str2;
        this.g = z2;
        this.h = mgaVar;
        this.i = ft6Var;
        this.j = z3;
    }

    @Override
    public final void a(ue6 ue6Var) {
        xe6 xe6Var;
        int i;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        z77 z77Var = this.c;
        if (!this.a[0] && this.b) {
            try {
                xe6Var = ye6.k(ue6Var, ave.i2, z77Var.q1());
            } catch (Exception e) {
                qe4.g(e, true);
                xe6Var = null;
            }
            ecf ecfVar = this.k;
            ecfVar.N.put(this.d, ue6Var);
            int[] iArr = this.e;
            if (xe6Var != null && iArr[0] == xe6Var.c && xe6Var.d <= iArr[1] && z77Var.k.translatedUntranslatedStart >= 0) {
                ws7.f(ecfVar.currentAccount).k(ws7.P1, z77Var);
                return;
            }
            int i3 = -1;
            if (xe6Var == null) {
                i = -1;
            } else {
                i = xe6Var.c;
            }
            iArr[0] = i;
            if (xe6Var != null) {
                i3 = xe6Var.d;
            }
            iArr[1] = i3;
            if (xe6Var == null) {
                TLRPC.TL_textWithEntities tL_textWithEntities2 = ue6Var.a;
                i2 = ue6Var.b;
                tL_textWithEntities = tL_textWithEntities2;
            } else {
                tL_textWithEntities = xe6Var.a;
                i2 = xe6Var.b;
            }
            ecfVar.a(this.c, false, tL_textWithEntities, Math.max(0, i2), this.f, this.g, false);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (this.a[0]) {
            return;
        }
        this.h.run();
        ecf ecfVar = this.k;
        HashMap hashMap = ecfVar.N;
        String str = this.d;
        hashMap.remove(str);
        if (tL_textWithEntities != null && this.b) {
            ecfVar.O.add(str);
        }
        if (tL_textWithEntities == null) {
            this.i.run();
            ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
            return;
        }
        ecfVar.a(this.c, this.j, tL_textWithEntities, -1, this.f, this.g, true);
    }
}
