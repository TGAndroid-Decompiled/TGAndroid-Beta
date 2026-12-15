package defpackage;

import java.util.Arrays;
public final class kcc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final zbc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = nmc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public kcc(zbc zbcVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = zbcVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        k7f.f(z2);
        this.b = zbcVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kcc.class == obj.getClass()) {
                kcc kccVar = (kcc) obj;
                if (this.c == kccVar.c && this.b.equals(kccVar.b) && Arrays.equals(this.d, kccVar.d) && Arrays.equals(this.e, kccVar.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.d);
        return Arrays.hashCode(this.e) + ((hashCode + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
