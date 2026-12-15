package defpackage;

import java.util.ArrayList;
public final class a9a extends yp {
    public final byte c;
    public final paa d;

    public a9a(paa paaVar, byte b) {
        this.c = b;
        this.d = paaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        paa paaVar = this.d;
        switch (b) {
            case 0:
                if (paaVar.x0.indexOfKey(i) < 0 && paaVar.A0.indexOfKey(i) < 0 && i != paaVar.f && i != paaVar.E && i != paaVar.n && i != paaVar.h && i != paaVar.w && i != paaVar.a && i != paaVar.y) {
                    if ((i >= paaVar.F && i < paaVar.G) || paaVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return paaVar.s0.J;
            default:
                y9a y9aVar = paaVar.r0;
                int d = y9aVar.d(i);
                if (d == 6) {
                    return paaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                paa paaVar2 = y9aVar.s;
                if (paaVar2.a0 == 14) {
                    ArrayList arrayList = paaVar2.D1;
                    if (arrayList != null && i >= (i2 = y9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = y9aVar.c;
                    if (i > i3 && (i - i3) - 1 < paaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
