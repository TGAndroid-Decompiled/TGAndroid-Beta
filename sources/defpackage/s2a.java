package defpackage;

import java.util.ArrayList;
public final class s2a extends yp {
    public final byte c;
    public final g4a d;

    public s2a(g4a g4aVar, byte b) {
        this.c = b;
        this.d = g4aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        g4a g4aVar = this.d;
        switch (b) {
            case 0:
                if (g4aVar.x0.indexOfKey(i) < 0 && g4aVar.A0.indexOfKey(i) < 0 && i != g4aVar.f && i != g4aVar.E && i != g4aVar.n && i != g4aVar.h && i != g4aVar.w && i != g4aVar.a && i != g4aVar.y) {
                    if ((i >= g4aVar.F && i < g4aVar.G) || g4aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return g4aVar.s0.J;
            default:
                q3a q3aVar = g4aVar.r0;
                int d = q3aVar.d(i);
                if (d == 6) {
                    return g4aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                g4a g4aVar2 = q3aVar.s;
                if (g4aVar2.a0 == 14) {
                    ArrayList arrayList = g4aVar2.D1;
                    if (arrayList != null && i >= (i2 = q3aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = q3aVar.c;
                    if (i > i3 && (i - i3) - 1 < g4aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
