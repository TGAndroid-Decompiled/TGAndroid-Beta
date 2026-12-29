package defpackage;

import java.util.Arrays;
import java.util.List;
public final class on7 {
    public final mn7[] a;
    public final long b;

    public on7(List list) {
        this((mn7[]) list.toArray(new mn7[0]));
    }

    public final on7 a(mn7... mn7VarArr) {
        if (mn7VarArr.length == 0) {
            return this;
        }
        String str = lbf.a;
        mn7[] mn7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(mn7VarArr2, mn7VarArr2.length + mn7VarArr.length);
        System.arraycopy(mn7VarArr, 0, copyOf, mn7VarArr2.length, mn7VarArr.length);
        return new on7(this.b, (mn7[]) copyOf);
    }

    public final on7 b(on7 on7Var) {
        if (on7Var == null) {
            return this;
        }
        return a(on7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && on7.class == obj.getClass()) {
            on7 on7Var = (on7) obj;
            if (Arrays.equals(this.a, on7Var.a) && this.b == on7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return yuh.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = zt6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public on7(long j, mn7... mn7VarArr) {
        this.b = j;
        this.a = mn7VarArr;
    }

    public on7(mn7... mn7VarArr) {
        this(-9223372036854775807L, mn7VarArr);
    }
}
