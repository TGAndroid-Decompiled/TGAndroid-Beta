package defpackage;

import java.util.Arrays;
import java.util.Iterator;
public final class b00 implements Iterable, Cloneable {
    public static final String[] d = new String[0];
    public int a = 0;
    public String[] b;
    public String[] c;

    public b00() {
        String[] strArr = d;
        this.b = strArr;
        this.c = strArr;
    }

    public final int c(String str) {
        if (str != null) {
            for (int i = 0; i < this.a; i++) {
                if (str.equals(this.b[i])) {
                    return i;
                }
            }
            return -1;
        }
        qf6.j("Object must not be null");
        return 0;
    }

    public final Object clone() {
        try {
            b00 b00Var = (b00) super.clone();
            b00Var.a = this.a;
            String[] strArr = this.b;
            int i = this.a;
            String[] strArr2 = new String[i];
            System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
            this.b = strArr2;
            String[] strArr3 = this.c;
            int i2 = this.a;
            String[] strArr4 = new String[i2];
            System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
            this.c = strArr4;
            return b00Var;
        } catch (CloneNotSupportedException e) {
            une.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b00.class == obj.getClass()) {
            b00 b00Var = (b00) obj;
            if (this.a == b00Var.a && Arrays.equals(this.b, b00Var.b)) {
                return Arrays.equals(this.c, b00Var.c);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    @Override
    public final Iterator iterator() {
        return new w2(this);
    }
}
