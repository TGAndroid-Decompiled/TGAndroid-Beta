package defpackage;

import java.util.Arrays;
public final class occ {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final dcc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = smc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public occ(dcc dccVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = dccVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        o7f.f(z2);
        this.b = dccVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && occ.class == obj.getClass()) {
                occ occVar = (occ) obj;
                if (this.c == occVar.c && this.b.equals(occVar.b) && Arrays.equals(this.d, occVar.d) && Arrays.equals(this.e, occVar.e)) {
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
