package defpackage;

import java.util.ArrayList;
public final class u4a extends xo {
    public final byte c;
    public final i6a d;

    public u4a(i6a i6aVar, byte b) {
        this.c = b;
        this.d = i6aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        i6a i6aVar = this.d;
        switch (b) {
            case 0:
                if (i6aVar.x0.indexOfKey(i) < 0 && i6aVar.A0.indexOfKey(i) < 0 && i != i6aVar.f && i != i6aVar.E && i != i6aVar.n && i != i6aVar.h && i != i6aVar.w && i != i6aVar.a && i != i6aVar.y) {
                    if ((i >= i6aVar.F && i < i6aVar.G) || i6aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return i6aVar.s0.J;
            default:
                s5a s5aVar = i6aVar.r0;
                int d = s5aVar.d(i);
                if (d == 6) {
                    return i6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                i6a i6aVar2 = s5aVar.s;
                if (i6aVar2.a0 == 14) {
                    ArrayList arrayList = i6aVar2.D1;
                    if (arrayList != null && i >= (i2 = s5aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = s5aVar.c;
                    if (i > i3 && (i - i3) - 1 < i6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
