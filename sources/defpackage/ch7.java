package defpackage;

import java.util.Arrays;
import java.util.List;
public final class ch7 {
    public final ah7[] a;
    public final long b;

    public ch7(List list) {
        this((ah7[]) list.toArray(new ah7[0]));
    }

    public final ch7 a(ah7... ah7VarArr) {
        if (ah7VarArr.length == 0) {
            return this;
        }
        String str = xec.a;
        ah7[] ah7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(ah7VarArr2, ah7VarArr2.length + ah7VarArr.length);
        System.arraycopy(ah7VarArr, 0, copyOf, ah7VarArr2.length, ah7VarArr.length);
        return new ch7(this.b, (ah7[]) copyOf);
    }

    public final ch7 b(ch7 ch7Var) {
        if (ch7Var == null) {
            return this;
        }
        return a(ch7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ch7.class == obj.getClass()) {
            ch7 ch7Var = (ch7) obj;
            if (Arrays.equals(this.a, ch7Var.a) && this.b == ch7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return qve.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = uv6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public ch7(long j, ah7... ah7VarArr) {
        this.b = j;
        this.a = ah7VarArr;
    }

    public ch7(ah7... ah7VarArr) {
        this(-9223372036854775807L, ah7VarArr);
    }
}
