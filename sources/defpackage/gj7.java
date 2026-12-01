package defpackage;

import java.util.Arrays;
import java.util.List;
public final class gj7 {
    public final ej7[] a;
    public final long b;

    public gj7(List list) {
        this((ej7[]) list.toArray(new ej7[0]));
    }

    public final gj7 a(ej7... ej7VarArr) {
        if (ej7VarArr.length == 0) {
            return this;
        }
        String str = mhc.a;
        ej7[] ej7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(ej7VarArr2, ej7VarArr2.length + ej7VarArr.length);
        System.arraycopy(ej7VarArr, 0, copyOf, ej7VarArr2.length, ej7VarArr.length);
        return new gj7(this.b, (ej7[]) copyOf);
    }

    public final gj7 b(gj7 gj7Var) {
        if (gj7Var == null) {
            return this;
        }
        return a(gj7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gj7.class == obj.getClass()) {
            gj7 gj7Var = (gj7) obj;
            if (Arrays.equals(this.a, gj7Var.a) && this.b == gj7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return tye.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = rw6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public gj7(long j, ej7... ej7VarArr) {
        this.b = j;
        this.a = ej7VarArr;
    }

    public gj7(ej7... ej7VarArr) {
        this(-9223372036854775807L, ej7VarArr);
    }
}
