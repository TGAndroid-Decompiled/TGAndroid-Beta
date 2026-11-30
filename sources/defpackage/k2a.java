package defpackage;

import java.util.ArrayList;
public final class k2a extends yo {
    public final byte c;
    public final y3a d;

    public k2a(y3a y3aVar, byte b) {
        this.c = b;
        this.d = y3aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        y3a y3aVar = this.d;
        switch (b) {
            case 0:
                if (y3aVar.x0.indexOfKey(i) < 0 && y3aVar.A0.indexOfKey(i) < 0 && i != y3aVar.f && i != y3aVar.E && i != y3aVar.n && i != y3aVar.h && i != y3aVar.w && i != y3aVar.a && i != y3aVar.y) {
                    if ((i >= y3aVar.F && i < y3aVar.G) || y3aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return y3aVar.s0.J;
            default:
                i3a i3aVar = y3aVar.r0;
                int d = i3aVar.d(i);
                if (d == 6) {
                    return y3aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                y3a y3aVar2 = i3aVar.s;
                if (y3aVar2.a0 == 14) {
                    ArrayList arrayList = y3aVar2.D1;
                    if (arrayList != null && i >= (i2 = i3aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = i3aVar.c;
                    if (i > i3 && (i - i3) - 1 < y3aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
