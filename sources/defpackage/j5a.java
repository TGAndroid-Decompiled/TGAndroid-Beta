package defpackage;

import java.util.ArrayList;
public final class j5a extends kp {
    public final byte c;
    public final x6a d;

    public j5a(x6a x6aVar, byte b) {
        this.c = b;
        this.d = x6aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        x6a x6aVar = this.d;
        switch (b) {
            case 0:
                if (x6aVar.x0.indexOfKey(i) < 0 && x6aVar.A0.indexOfKey(i) < 0 && i != x6aVar.f && i != x6aVar.E && i != x6aVar.n && i != x6aVar.h && i != x6aVar.w && i != x6aVar.a && i != x6aVar.y) {
                    if ((i >= x6aVar.F && i < x6aVar.G) || x6aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return x6aVar.s0.J;
            default:
                h6a h6aVar = x6aVar.r0;
                int d = h6aVar.d(i);
                if (d == 6) {
                    return x6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                x6a x6aVar2 = h6aVar.s;
                if (x6aVar2.a0 == 14) {
                    ArrayList arrayList = x6aVar2.D1;
                    if (arrayList != null && i >= (i2 = h6aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = h6aVar.c;
                    if (i > i3 && (i - i3) - 1 < x6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
