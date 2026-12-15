package defpackage;

import java.util.ArrayList;
public final class u8a extends yp {
    public final byte c;
    public final jaa d;

    public u8a(jaa jaaVar, byte b) {
        this.c = b;
        this.d = jaaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        jaa jaaVar = this.d;
        switch (b) {
            case 0:
                if (jaaVar.x0.indexOfKey(i) < 0 && jaaVar.A0.indexOfKey(i) < 0 && i != jaaVar.f && i != jaaVar.E && i != jaaVar.n && i != jaaVar.h && i != jaaVar.w && i != jaaVar.a && i != jaaVar.y) {
                    if ((i >= jaaVar.F && i < jaaVar.G) || jaaVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return jaaVar.s0.J;
            default:
                s9a s9aVar = jaaVar.r0;
                int d = s9aVar.d(i);
                if (d == 6) {
                    return jaaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                jaa jaaVar2 = s9aVar.s;
                if (jaaVar2.a0 == 14) {
                    ArrayList arrayList = jaaVar2.D1;
                    if (arrayList != null && i >= (i2 = s9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = s9aVar.c;
                    if (i > i3 && (i - i3) - 1 < jaaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
