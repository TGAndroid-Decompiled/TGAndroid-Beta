package defpackage;

import java.util.ArrayList;
public final class vaa extends yp {
    public final byte c;
    public final jca d;

    public vaa(jca jcaVar, byte b) {
        this.c = b;
        this.d = jcaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        jca jcaVar = this.d;
        switch (b) {
            case 0:
                if (jcaVar.x0.indexOfKey(i) < 0 && jcaVar.A0.indexOfKey(i) < 0 && i != jcaVar.f && i != jcaVar.E && i != jcaVar.n && i != jcaVar.h && i != jcaVar.w && i != jcaVar.a && i != jcaVar.y) {
                    if ((i >= jcaVar.F && i < jcaVar.G) || jcaVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return jcaVar.s0.J;
            default:
                tba tbaVar = jcaVar.r0;
                int d = tbaVar.d(i);
                if (d == 6) {
                    return jcaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                jca jcaVar2 = tbaVar.s;
                if (jcaVar2.a0 == 14) {
                    ArrayList arrayList = jcaVar2.D1;
                    if (arrayList != null && i >= (i2 = tbaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = tbaVar.c;
                    if (i > i3 && (i - i3) - 1 < jcaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
