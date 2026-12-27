package defpackage;

import java.util.ArrayList;
public final class cia extends xq {
    public final byte c;
    public final pja d;

    public cia(pja pjaVar, byte b) {
        this.c = b;
        this.d = pjaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        pja pjaVar = this.d;
        switch (b) {
            case 0:
                if (pjaVar.A0.indexOfKey(i) < 0 && pjaVar.D0.indexOfKey(i) < 0 && i != pjaVar.f && i != pjaVar.H && i != pjaVar.n && i != pjaVar.h && i != pjaVar.w && i != pjaVar.a && i != pjaVar.y) {
                    if ((i >= pjaVar.I && i < pjaVar.J) || pjaVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return pjaVar.v0.J;
            default:
                aja ajaVar = pjaVar.u0;
                int d = ajaVar.d(i);
                if (d == 6) {
                    return pjaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                pja pjaVar2 = ajaVar.s;
                if (pjaVar2.d0 == 14) {
                    ArrayList arrayList = pjaVar2.G1;
                    if (arrayList != null && i >= (i2 = ajaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = ajaVar.c;
                    if (i > i3 && (i - i3) - 1 < pjaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
