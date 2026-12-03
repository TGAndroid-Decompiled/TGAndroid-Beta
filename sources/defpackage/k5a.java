package defpackage;

import java.util.ArrayList;
public final class k5a extends lp {
    public final byte c;
    public final y6a d;

    public k5a(y6a y6aVar, byte b) {
        this.c = b;
        this.d = y6aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        y6a y6aVar = this.d;
        switch (b) {
            case 0:
                if (y6aVar.x0.indexOfKey(i) < 0 && y6aVar.A0.indexOfKey(i) < 0 && i != y6aVar.f && i != y6aVar.E && i != y6aVar.n && i != y6aVar.h && i != y6aVar.w && i != y6aVar.a && i != y6aVar.y) {
                    if ((i >= y6aVar.F && i < y6aVar.G) || y6aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return y6aVar.s0.J;
            default:
                i6a i6aVar = y6aVar.r0;
                int d = i6aVar.d(i);
                if (d == 6) {
                    return y6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                y6a y6aVar2 = i6aVar.s;
                if (y6aVar2.a0 == 14) {
                    ArrayList arrayList = y6aVar2.D1;
                    if (arrayList != null && i >= (i2 = i6aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = i6aVar.c;
                    if (i > i3 && (i - i3) - 1 < y6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
