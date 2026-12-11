package defpackage;

import java.util.Arrays;
import java.util.List;
public final class kl7 {
    public final il7[] a;
    public final long b;

    public kl7(List list) {
        this((il7[]) list.toArray(new il7[0]));
    }

    public final kl7 a(il7... il7VarArr) {
        if (il7VarArr.length == 0) {
            return this;
        }
        String str = nkc.a;
        il7[] il7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(il7VarArr2, il7VarArr2.length + il7VarArr.length);
        System.arraycopy(il7VarArr, 0, copyOf, il7VarArr2.length, il7VarArr.length);
        return new kl7(this.b, (il7[]) copyOf);
    }

    public final kl7 b(kl7 kl7Var) {
        if (kl7Var == null) {
            return this;
        }
        return a(kl7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kl7.class == obj.getClass()) {
            kl7 kl7Var = (kl7) obj;
            if (Arrays.equals(this.a, kl7Var.a) && this.b == kl7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z1f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = xz6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public kl7(long j, il7... il7VarArr) {
        this.b = j;
        this.a = il7VarArr;
    }

    public kl7(il7... il7VarArr) {
        this(-9223372036854775807L, il7VarArr);
    }
}
