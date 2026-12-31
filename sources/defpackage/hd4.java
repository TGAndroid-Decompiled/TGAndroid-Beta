package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class hd4 {
    public final String a;
    public final Map b;

    public hd4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static nw3 a(String str) {
        return new nw3(str, (byte) 4);
    }

    public static hd4 c(String str) {
        return new hd4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hd4) {
                hd4 hd4Var = (hd4) obj;
                if (this.a.equals(hd4Var.a) && this.b.equals(hd4Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + "}";
    }
}
