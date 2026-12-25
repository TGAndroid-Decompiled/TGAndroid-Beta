package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class hj4 {
    public final String a;
    public final Map b;

    public hj4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static zl2 a(String str) {
        return new zl2(str);
    }

    public static hj4 c(String str) {
        return new hj4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hj4) {
                hj4 hj4Var = (hj4) obj;
                if (this.a.equals(hj4Var.a) && this.b.equals(hj4Var.b)) {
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
