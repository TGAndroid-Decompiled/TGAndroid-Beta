package defpackage;
public final class lk7 {
    public final vk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final lk7 e;
    public final int f;

    public lk7(qk4 qk4Var, vk7 vk7Var, int i, int i2, int i3, lk7 lk7Var, yjc yjcVar) {
        int i4;
        int i5;
        this.a = vk7Var;
        this.b = i;
        vk7 vk7Var2 = vk7.BYTE;
        if (vk7Var != vk7Var2 && lk7Var != null) {
            i4 = lk7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = lk7Var;
        boolean z = false;
        if (lk7Var != null) {
            i5 = lk7Var.f;
        } else {
            i5 = 0;
        }
        if ((vk7Var == vk7Var2 && lk7Var == null && i4 != 0) || (lk7Var != null && i4 != lk7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (lk7Var == null || vk7Var != lk7Var.a || z) ? i5 + vk7Var.a(yjcVar) + 4 : i5;
        int ordinal = vk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) qk4Var.b).substring(i, i3 + i).getBytes(((zu3) qk4Var.c).a[i2].charset()).length << 3;
                    if (z) {
                        i5 += 12;
                    }
                }
            } else {
                i5 += i3 != 1 ? 11 : 6;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    i6 = 7;
                } else {
                    i6 = 10;
                }
            }
            i5 += i6;
        }
        this.f = i5;
    }
}
