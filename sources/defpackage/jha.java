package defpackage;

import java.util.ArrayList;
public final class jha extends zq {
    public final byte c;
    public final xia d;

    public jha(xia xiaVar, byte b) {
        this.c = b;
        this.d = xiaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        xia xiaVar = this.d;
        switch (b) {
            case 0:
                if (xiaVar.A0.indexOfKey(i) < 0 && xiaVar.D0.indexOfKey(i) < 0 && i != xiaVar.f && i != xiaVar.H && i != xiaVar.n && i != xiaVar.h && i != xiaVar.w && i != xiaVar.a && i != xiaVar.y) {
                    if ((i >= xiaVar.I && i < xiaVar.J) || xiaVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return xiaVar.v0.J;
            default:
                hia hiaVar = xiaVar.u0;
                int d = hiaVar.d(i);
                if (d == 6) {
                    return xiaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                xia xiaVar2 = hiaVar.s;
                if (xiaVar2.d0 == 14) {
                    ArrayList arrayList = xiaVar2.G1;
                    if (arrayList != null && i >= (i2 = hiaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = hiaVar.c;
                    if (i > i3 && (i - i3) - 1 < xiaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
