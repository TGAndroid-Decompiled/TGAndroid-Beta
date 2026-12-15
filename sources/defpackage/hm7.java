package defpackage;

import java.util.Arrays;
import java.util.List;
public final class hm7 {
    public final fm7[] a;
    public final long b;

    public hm7(List list) {
        this((fm7[]) list.toArray(new fm7[0]));
    }

    public final hm7 a(fm7... fm7VarArr) {
        if (fm7VarArr.length == 0) {
            return this;
        }
        String str = gmc.a;
        fm7[] fm7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(fm7VarArr2, fm7VarArr2.length + fm7VarArr.length);
        System.arraycopy(fm7VarArr, 0, copyOf, fm7VarArr2.length, fm7VarArr.length);
        return new hm7(this.b, (fm7[]) copyOf);
    }

    public final hm7 b(hm7 hm7Var) {
        if (hm7Var == null) {
            return this;
        }
        return a(hm7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hm7.class == obj.getClass()) {
            hm7 hm7Var = (hm7) obj;
            if (Arrays.equals(this.a, hm7Var.a) && this.b == hm7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t3f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = a37.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public hm7(long j, fm7... fm7VarArr) {
        this.b = j;
        this.a = fm7VarArr;
    }

    public hm7(fm7... fm7VarArr) {
        this(-9223372036854775807L, fm7VarArr);
    }
}
