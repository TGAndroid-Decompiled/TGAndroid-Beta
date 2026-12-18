package defpackage;

import java.util.Map;
public final class tz implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public uz c;

    public final Object clone() {
        try {
            return (tz) super.clone();
        } catch (CloneNotSupportedException e) {
            nhc.n(e);
            return null;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tz.class == obj.getClass()) {
            tz tzVar = (tz) obj;
            String str = this.a;
            String str2 = tzVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = tzVar.b;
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
        uz uzVar = this.c;
        String str3 = this.a;
        int f = uzVar.f(str3);
        String str4 = "";
        if (f != -1 && (str = uzVar.c[f]) != null) {
            str4 = str;
        }
        int f2 = uzVar.f(str3);
        if (f2 != -1) {
            uzVar.c[f2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
