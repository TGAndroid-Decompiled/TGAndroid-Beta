package defpackage;

import java.util.ArrayList;
public final class q7a extends xp {
    public final byte c;
    public final e9a d;

    public q7a(e9a e9aVar, byte b) {
        this.c = b;
        this.d = e9aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        e9a e9aVar = this.d;
        switch (b) {
            case 0:
                if (e9aVar.x0.indexOfKey(i) < 0 && e9aVar.A0.indexOfKey(i) < 0 && i != e9aVar.f && i != e9aVar.E && i != e9aVar.n && i != e9aVar.h && i != e9aVar.w && i != e9aVar.a && i != e9aVar.y) {
                    if ((i >= e9aVar.F && i < e9aVar.G) || e9aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return e9aVar.s0.J;
            default:
                o8a o8aVar = e9aVar.r0;
                int d = o8aVar.d(i);
                if (d == 6) {
                    return e9aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                e9a e9aVar2 = o8aVar.s;
                if (e9aVar2.a0 == 14) {
                    ArrayList arrayList = e9aVar2.D1;
                    if (arrayList != null && i >= (i2 = o8aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = o8aVar.c;
                    if (i > i3 && (i - i3) - 1 < e9aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
