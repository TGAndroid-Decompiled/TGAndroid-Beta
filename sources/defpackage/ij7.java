package defpackage;

import java.util.Arrays;
import java.util.List;
public final class ij7 {
    public final gj7[] a;
    public final long b;

    public ij7(List list) {
        this((gj7[]) list.toArray(new gj7[0]));
    }

    public final ij7 a(gj7... gj7VarArr) {
        if (gj7VarArr.length == 0) {
            return this;
        }
        String str = pjf.a;
        gj7[] gj7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(gj7VarArr2, gj7VarArr2.length + gj7VarArr.length);
        System.arraycopy(gj7VarArr, 0, copyOf, gj7VarArr2.length, gj7VarArr.length);
        return new ij7(this.b, (gj7[]) copyOf);
    }

    public final ij7 b(ij7 ij7Var) {
        if (ij7Var == null) {
            return this;
        }
        return a(ij7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ij7.class == obj.getClass()) {
            ij7 ij7Var = (ij7) obj;
            if (Arrays.equals(this.a, ij7Var.a) && this.b == ij7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return of4.h(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = zo6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public ij7(long j, gj7... gj7VarArr) {
        this.b = j;
        this.a = gj7VarArr;
    }

    public ij7(gj7... gj7VarArr) {
        this(-9223372036854775807L, gj7VarArr);
    }
}
