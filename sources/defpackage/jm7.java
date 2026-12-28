package defpackage;

import java.util.Arrays;
import java.util.List;
public final class jm7 {
    public final hm7[] a;
    public final long b;

    public jm7(List list) {
        this((hm7[]) list.toArray(new hm7[0]));
    }

    public final jm7 a(hm7... hm7VarArr) {
        if (hm7VarArr.length == 0) {
            return this;
        }
        String str = t7f.a;
        hm7[] hm7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(hm7VarArr2, hm7VarArr2.length + hm7VarArr.length);
        System.arraycopy(hm7VarArr, 0, copyOf, hm7VarArr2.length, hm7VarArr.length);
        return new jm7(this.b, (hm7[]) copyOf);
    }

    public final jm7 b(jm7 jm7Var) {
        if (jm7Var == null) {
            return this;
        }
        return a(jm7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jm7.class == obj.getClass()) {
            jm7 jm7Var = (jm7) obj;
            if (Arrays.equals(this.a, jm7Var.a) && this.b == jm7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return frh.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = ss6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public jm7(long j, hm7... hm7VarArr) {
        this.b = j;
        this.a = hm7VarArr;
    }

    public jm7(hm7... hm7VarArr) {
        this(-9223372036854775807L, hm7VarArr);
    }
}
