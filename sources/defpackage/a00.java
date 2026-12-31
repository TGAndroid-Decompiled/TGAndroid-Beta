package defpackage;

import java.util.Map;
public final class a00 implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public b00 c;

    public final Object clone() {
        try {
            return (a00) super.clone();
        } catch (CloneNotSupportedException e) {
            une.c(e);
            return null;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a00.class == obj.getClass()) {
            a00 a00Var = (a00) obj;
            String str = this.a;
            String str2 = a00Var.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = a00Var.b;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object getKey() {
        return this.a;
    }

    @Override
    public final Object getValue() {
        return this.b;
    }

    @Override
    public final int hashCode() {
        int i;
        String str = this.a;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    @Override
    public final Object setValue(Object obj) {
        String str;
        String str2 = (String) obj;
        b00 b00Var = this.c;
        String str3 = this.a;
        int c = b00Var.c(str3);
        String str4 = "";
        if (c != -1 && (str = b00Var.c[c]) != null) {
            str4 = str;
        }
        int c2 = b00Var.c(str3);
        if (c2 != -1) {
            b00Var.c[c2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
