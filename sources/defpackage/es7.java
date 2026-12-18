package defpackage;

import java.util.Arrays;
import java.util.List;
public final class es7 {
    public final cs7[] a;
    public final long b;

    public es7(List list) {
        this((cs7[]) list.toArray(new cs7[0]));
    }

    public final es7 a(cs7... cs7VarArr) {
        if (cs7VarArr.length == 0) {
            return this;
        }
        String str = ovc.a;
        cs7[] cs7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(cs7VarArr2, cs7VarArr2.length + cs7VarArr.length);
        System.arraycopy(cs7VarArr, 0, copyOf, cs7VarArr2.length, cs7VarArr.length);
        return new es7(this.b, (cs7[]) copyOf);
    }

    public final es7 b(es7 es7Var) {
        if (es7Var == null) {
            return this;
        }
        return a(es7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && es7.class == obj.getClass()) {
            es7 es7Var = (es7) obj;
            if (Arrays.equals(this.a, es7Var.a) && this.b == es7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return tef.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String l;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            l = "";
        } else {
            l = ny6.l(j, ", presentationTimeUs=");
        }
        sb.append(l);
        return sb.toString();
    }

    public es7(long j, cs7... cs7VarArr) {
        this.b = j;
        this.a = cs7VarArr;
    }

    public es7(cs7... cs7VarArr) {
        this(-9223372036854775807L, cs7VarArr);
    }
}
