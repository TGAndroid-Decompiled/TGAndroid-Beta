package defpackage;

import java.util.Arrays;
import java.util.List;
public final class ak7 {
    public final yj7[] a;
    public final long b;

    public ak7(List list) {
        this((yj7[]) list.toArray(new yj7[0]));
    }

    public final ak7 a(yj7... yj7VarArr) {
        if (yj7VarArr.length == 0) {
            return this;
        }
        String str = hic.a;
        yj7[] yj7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(yj7VarArr2, yj7VarArr2.length + yj7VarArr.length);
        System.arraycopy(yj7VarArr, 0, copyOf, yj7VarArr2.length, yj7VarArr.length);
        return new ak7(this.b, (yj7[]) copyOf);
    }

    public final ak7 b(ak7 ak7Var) {
        if (ak7Var == null) {
            return this;
        }
        return a(ak7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ak7.class == obj.getClass()) {
            ak7 ak7Var = (ak7) obj;
            if (Arrays.equals(this.a, ak7Var.a) && this.b == ak7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return rze.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = ny6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public ak7(long j, yj7... yj7VarArr) {
        this.b = j;
        this.a = yj7VarArr;
    }

    public ak7(yj7... yj7VarArr) {
        this(-9223372036854775807L, yj7VarArr);
    }
}
