package defpackage;

import java.util.ArrayList;
public final class t4a extends xo {
    public final byte c;
    public final h6a d;

    public t4a(h6a h6aVar, byte b) {
        this.c = b;
        this.d = h6aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        h6a h6aVar = this.d;
        switch (b) {
            case 0:
                if (h6aVar.x0.indexOfKey(i) < 0 && h6aVar.A0.indexOfKey(i) < 0 && i != h6aVar.f && i != h6aVar.E && i != h6aVar.n && i != h6aVar.h && i != h6aVar.w && i != h6aVar.a && i != h6aVar.y) {
                    if ((i >= h6aVar.F && i < h6aVar.G) || h6aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return h6aVar.s0.J;
            default:
                r5a r5aVar = h6aVar.r0;
                int d = r5aVar.d(i);
                if (d == 6) {
                    return h6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                h6a h6aVar2 = r5aVar.s;
                if (h6aVar2.a0 == 14) {
                    ArrayList arrayList = h6aVar2.D1;
                    if (arrayList != null && i >= (i2 = r5aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = r5aVar.c;
                    if (i > i3 && (i - i3) - 1 < h6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
