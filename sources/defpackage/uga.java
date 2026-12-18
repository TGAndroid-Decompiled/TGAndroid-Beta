package defpackage;

import java.util.ArrayList;
public final class uga extends zp {
    public final byte c;
    public final iia d;

    public uga(iia iiaVar, byte b) {
        this.c = b;
        this.d = iiaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        iia iiaVar = this.d;
        switch (b) {
            case 0:
                if (iiaVar.A0.indexOfKey(i) < 0 && iiaVar.D0.indexOfKey(i) < 0 && i != iiaVar.f && i != iiaVar.H && i != iiaVar.n && i != iiaVar.h && i != iiaVar.w && i != iiaVar.a && i != iiaVar.y) {
                    if ((i >= iiaVar.I && i < iiaVar.J) || iiaVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return iiaVar.v0.J;
            default:
                sha shaVar = iiaVar.u0;
                int d = shaVar.d(i);
                if (d == 6) {
                    return iiaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                iia iiaVar2 = shaVar.s;
                if (iiaVar2.d0 == 14) {
                    ArrayList arrayList = iiaVar2.G1;
                    if (arrayList != null && i >= (i2 = shaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = shaVar.c;
                    if (i > i3 && (i - i3) - 1 < iiaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
