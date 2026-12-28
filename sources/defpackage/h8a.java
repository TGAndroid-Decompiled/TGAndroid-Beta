package defpackage;

import java.util.ArrayList;
public final class h8a extends kq {
    public final byte c;
    public final v9a d;

    public h8a(v9a v9aVar, byte b) {
        this.c = b;
        this.d = v9aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        v9a v9aVar = this.d;
        switch (b) {
            case 0:
                if (v9aVar.A0.indexOfKey(i) < 0 && v9aVar.D0.indexOfKey(i) < 0 && i != v9aVar.f && i != v9aVar.H && i != v9aVar.n && i != v9aVar.h && i != v9aVar.w && i != v9aVar.a && i != v9aVar.y) {
                    if ((i >= v9aVar.I && i < v9aVar.J) || v9aVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return v9aVar.v0.J;
            default:
                g9a g9aVar = v9aVar.u0;
                int d = g9aVar.d(i);
                if (d == 6) {
                    return v9aVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                v9a v9aVar2 = g9aVar.s;
                if (v9aVar2.d0 == 14) {
                    ArrayList arrayList = v9aVar2.G1;
                    if (arrayList != null && i >= (i2 = g9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = g9aVar.c;
                    if (i > i3 && (i - i3) - 1 < v9aVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
