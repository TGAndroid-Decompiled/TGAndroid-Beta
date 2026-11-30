package defpackage;

import java.util.ArrayList;
public final class r3a extends yo {
    public final byte c;
    public final f5a d;

    public r3a(f5a f5aVar, byte b) {
        this.c = b;
        this.d = f5aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        f5a f5aVar = this.d;
        switch (b) {
            case 0:
                if (f5aVar.x0.indexOfKey(i) < 0 && f5aVar.A0.indexOfKey(i) < 0 && i != f5aVar.f && i != f5aVar.E && i != f5aVar.n && i != f5aVar.h && i != f5aVar.w && i != f5aVar.a && i != f5aVar.y) {
                    if ((i >= f5aVar.F && i < f5aVar.G) || f5aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return f5aVar.s0.J;
            default:
                p4a p4aVar = f5aVar.r0;
                int d = p4aVar.d(i);
                if (d == 6) {
                    return f5aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                f5a f5aVar2 = p4aVar.s;
                if (f5aVar2.a0 == 14) {
                    ArrayList arrayList = f5aVar2.D1;
                    if (arrayList != null && i >= (i2 = p4aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = p4aVar.c;
                    if (i > i3 && (i - i3) - 1 < f5aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
