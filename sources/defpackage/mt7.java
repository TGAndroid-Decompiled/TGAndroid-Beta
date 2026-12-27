package defpackage;

import java.util.Arrays;
import java.util.List;
public final class mt7 {
    public final kt7[] a;
    public final long b;

    public mt7(List list) {
        this((kt7[]) list.toArray(new kt7[0]));
    }

    public final mt7 a(kt7... kt7VarArr) {
        if (kt7VarArr.length == 0) {
            return this;
        }
        String str = ghe.a;
        kt7[] kt7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(kt7VarArr2, kt7VarArr2.length + kt7VarArr.length);
        System.arraycopy(kt7VarArr, 0, copyOf, kt7VarArr2.length, kt7VarArr.length);
        return new mt7(this.b, (kt7[]) copyOf);
    }

    public final mt7 b(mt7 mt7Var) {
        if (mt7Var == null) {
            return this;
        }
        return a(mt7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mt7.class == obj.getClass()) {
            mt7 mt7Var = (mt7) obj;
            if (Arrays.equals(this.a, mt7Var.a) && this.b == mt7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return q0h.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String m;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            m = "";
        } else {
            m = qz6.m(j, ", presentationTimeUs=");
        }
        sb.append(m);
        return sb.toString();
    }

    public mt7(long j, kt7... kt7VarArr) {
        this.b = j;
        this.a = kt7VarArr;
    }

    public mt7(kt7... kt7VarArr) {
        this(-9223372036854775807L, kt7VarArr);
    }
}
