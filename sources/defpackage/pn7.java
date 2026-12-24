package defpackage;

import java.util.Arrays;
import java.util.List;
public final class pn7 {
    public final nn7[] a;
    public final long b;

    public pn7(List list) {
        this((nn7[]) list.toArray(new nn7[0]));
    }

    public final pn7 a(nn7... nn7VarArr) {
        if (nn7VarArr.length == 0) {
            return this;
        }
        String str = spc.a;
        nn7[] nn7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(nn7VarArr2, nn7VarArr2.length + nn7VarArr.length);
        System.arraycopy(nn7VarArr, 0, copyOf, nn7VarArr2.length, nn7VarArr.length);
        return new pn7(this.b, (nn7[]) copyOf);
    }

    public final pn7 b(pn7 pn7Var) {
        if (pn7Var == null) {
            return this;
        }
        return a(pn7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pn7.class == obj.getClass()) {
            pn7 pn7Var = (pn7) obj;
            if (Arrays.equals(this.a, pn7Var.a) && this.b == pn7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return l7f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = j47.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public pn7(long j, nn7... nn7VarArr) {
        this.b = j;
        this.a = nn7VarArr;
    }

    public pn7(nn7... nn7VarArr) {
        this(-9223372036854775807L, nn7VarArr);
    }
}
