package defpackage;

import java.util.ArrayList;
public final class jia extends zq {
    public final byte c;
    public final xja d;

    public jia(xja xjaVar, byte b) {
        this.c = b;
        this.d = xjaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        xja xjaVar = this.d;
        switch (b) {
            case 0:
                if (xjaVar.A0.indexOfKey(i) < 0 && xjaVar.D0.indexOfKey(i) < 0 && i != xjaVar.f && i != xjaVar.H && i != xjaVar.n && i != xjaVar.h && i != xjaVar.w && i != xjaVar.a && i != xjaVar.y) {
                    if ((i >= xjaVar.I && i < xjaVar.J) || xjaVar.U) {
                        return 8;
                    }
                    return 5;
                }
                return xjaVar.v0.J;
            default:
                ija ijaVar = xjaVar.u0;
                int d = ijaVar.d(i);
                if (d == 6) {
                    return xjaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                xja xjaVar2 = ijaVar.s;
                if (xjaVar2.d0 == 14) {
                    ArrayList arrayList = xjaVar2.G1;
                    if (arrayList != null && i >= (i2 = ijaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = ijaVar.c;
                    if (i > i3 && (i - i3) - 1 < xjaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
