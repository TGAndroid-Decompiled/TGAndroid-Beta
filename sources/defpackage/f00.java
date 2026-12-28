package defpackage;

import java.util.Arrays;
import java.util.Iterator;
public final class f00 implements Iterable, Cloneable {
    public static final String[] d = new String[0];
    public int a = 0;
    public String[] b;
    public String[] c;

    public f00() {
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
        ji6.l("Object must not be null");
        return 0;
    }

    public final Object clone() {
        try {
            f00 f00Var = (f00) super.clone();
            f00Var.a = this.a;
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
            return f00Var;
        } catch (CloneNotSupportedException e) {
            wte.l(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f00.class == obj.getClass()) {
            f00 f00Var = (f00) obj;
            if (this.a == f00Var.a && Arrays.equals(this.b, f00Var.b)) {
                return Arrays.equals(this.c, f00Var.c);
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
        return new v2(this);
    }
}
