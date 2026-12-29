package defpackage;

import java.util.Arrays;
public final class k0f {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final a0f b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = lbf.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public k0f(a0f a0fVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = a0fVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.f(z2);
        this.b = a0fVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && k0f.class == obj.getClass()) {
                k0f k0fVar = (k0f) obj;
                if (this.c == k0fVar.c && this.b.equals(k0fVar.b) && Arrays.equals(this.d, k0fVar.d) && Arrays.equals(this.e, k0fVar.e)) {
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
