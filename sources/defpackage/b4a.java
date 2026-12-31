package defpackage;

import java.util.ArrayList;
public final class b4a extends mq {
    public final byte c;
    public final q5a d;

    public b4a(q5a q5aVar, byte b) {
        this.c = b;
        this.d = q5aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        q5a q5aVar = this.d;
        switch (b) {
            case 0:
                if (q5aVar.A0.indexOfKey(i) < 0 && q5aVar.D0.indexOfKey(i) < 0 && i != q5aVar.f && i != q5aVar.H && i != q5aVar.n && i != q5aVar.h && i != q5aVar.w && i != q5aVar.a && i != q5aVar.y) {
                    if ((i >= q5aVar.I && i < q5aVar.J) || q5aVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return q5aVar.v0.J;
            default:
                a5a a5aVar = q5aVar.u0;
                int d = a5aVar.d(i);
                if (d == 6) {
                    return q5aVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                q5a q5aVar2 = a5aVar.s;
                if (q5aVar2.d0 == 14) {
                    ArrayList arrayList = q5aVar2.G1;
                    if (arrayList != null && i >= (i2 = a5aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = a5aVar.c;
                    if (i > i3 && (i - i3) - 1 < q5aVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
