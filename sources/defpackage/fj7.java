package defpackage;

import java.util.Arrays;
import java.util.List;
public final class fj7 {
    public final dj7[] a;
    public final long b;

    public fj7(List list) {
        this((dj7[]) list.toArray(new dj7[0]));
    }

    public final fj7 a(dj7... dj7VarArr) {
        if (dj7VarArr.length == 0) {
            return this;
        }
        String str = ghc.a;
        dj7[] dj7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(dj7VarArr2, dj7VarArr2.length + dj7VarArr.length);
        System.arraycopy(dj7VarArr, 0, copyOf, dj7VarArr2.length, dj7VarArr.length);
        return new fj7(this.b, (dj7[]) copyOf);
    }

    public final fj7 b(fj7 fj7Var) {
        if (fj7Var == null) {
            return this;
        }
        return a(fj7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fj7.class == obj.getClass()) {
            fj7 fj7Var = (fj7) obj;
            if (Arrays.equals(this.a, fj7Var.a) && this.b == fj7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return pye.b(this.b) + (Arrays.hashCode(this.a) * 31);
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

    public fj7(long j, dj7... dj7VarArr) {
        this.b = j;
        this.a = dj7VarArr;
    }

    public fj7(dj7... dj7VarArr) {
        this(-9223372036854775807L, dj7VarArr);
    }
}
