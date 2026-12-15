package defpackage;

import java.util.Arrays;
import java.util.List;
public final class km7 {
    public final im7[] a;
    public final long b;

    public km7(List list) {
        this((im7[]) list.toArray(new im7[0]));
    }

    public final km7 a(im7... im7VarArr) {
        if (im7VarArr.length == 0) {
            return this;
        }
        String str = nmc.a;
        im7[] im7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(im7VarArr2, im7VarArr2.length + im7VarArr.length);
        System.arraycopy(im7VarArr, 0, copyOf, im7VarArr2.length, im7VarArr.length);
        return new km7(this.b, (im7[]) copyOf);
    }

    public final km7 b(km7 km7Var) {
        if (km7Var == null) {
            return this;
        }
        return a(km7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && km7.class == obj.getClass()) {
            km7 km7Var = (km7) obj;
            if (Arrays.equals(this.a, km7Var.a) && this.b == km7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return d4f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = d37.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public km7(long j, im7... im7VarArr) {
        this.b = j;
        this.a = im7VarArr;
    }

    public km7(im7... im7VarArr) {
        this(-9223372036854775807L, im7VarArr);
    }
}
