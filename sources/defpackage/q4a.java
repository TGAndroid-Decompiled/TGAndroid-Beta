package defpackage;

import java.util.ArrayList;
public final class q4a extends xo {
    public final byte c;
    public final e6a d;

    public q4a(e6a e6aVar, byte b) {
        this.c = b;
        this.d = e6aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        e6a e6aVar = this.d;
        switch (b) {
            case 0:
                if (e6aVar.x0.indexOfKey(i) < 0 && e6aVar.A0.indexOfKey(i) < 0 && i != e6aVar.f && i != e6aVar.E && i != e6aVar.n && i != e6aVar.h && i != e6aVar.w && i != e6aVar.a && i != e6aVar.y) {
                    if ((i >= e6aVar.F && i < e6aVar.G) || e6aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return e6aVar.s0.J;
            default:
                o5a o5aVar = e6aVar.r0;
                int d = o5aVar.d(i);
                if (d == 6) {
                    return e6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                e6a e6aVar2 = o5aVar.s;
                if (e6aVar2.a0 == 14) {
                    ArrayList arrayList = e6aVar2.D1;
                    if (arrayList != null && i >= (i2 = o5aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = o5aVar.c;
                    if (i > i3 && (i - i3) - 1 < e6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
