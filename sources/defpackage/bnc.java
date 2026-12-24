package defpackage;

import java.util.Arrays;
public final class bnc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final rmc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ayc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public bnc(rmc rmcVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = rmcVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.f(z2);
        this.b = rmcVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bnc.class == obj.getClass()) {
                bnc bncVar = (bnc) obj;
                if (this.c == bncVar.c && this.b.equals(bncVar.b) && Arrays.equals(this.d, bncVar.d) && Arrays.equals(this.e, bncVar.e)) {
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
