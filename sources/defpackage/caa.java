package defpackage;

import java.util.ArrayList;
public final class caa extends kq {
    public final byte c;
    public final qba d;

    public caa(qba qbaVar, byte b) {
        this.c = b;
        this.d = qbaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        qba qbaVar = this.d;
        switch (b) {
            case 0:
                if (qbaVar.A0.indexOfKey(i) < 0 && qbaVar.D0.indexOfKey(i) < 0 && i != qbaVar.f && i != qbaVar.H && i != qbaVar.n && i != qbaVar.h && i != qbaVar.w && i != qbaVar.a && i != qbaVar.y) {
                    if ((i >= qbaVar.I && i < qbaVar.J) || qbaVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return qbaVar.v0.J;
            default:
                bba bbaVar = qbaVar.u0;
                int d = bbaVar.d(i);
                if (d == 6) {
                    return qbaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                qba qbaVar2 = bbaVar.s;
                if (qbaVar2.d0 == 14) {
                    ArrayList arrayList = qbaVar2.G1;
                    if (arrayList != null && i >= (i2 = bbaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = bbaVar.c;
                    if (i > i3 && (i - i3) - 1 < qbaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
