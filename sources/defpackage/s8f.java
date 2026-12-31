package defpackage;

import java.util.Arrays;
public final class s8f {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final i8f b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = pjf.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public s8f(i8f i8fVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = i8fVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.f(z2);
        this.b = i8fVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s8f.class == obj.getClass()) {
                s8f s8fVar = (s8f) obj;
                if (this.c == s8fVar.c && this.b.equals(s8fVar.b) && Arrays.equals(this.d, s8fVar.d) && Arrays.equals(this.e, s8fVar.e)) {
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
