package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class ld4 {
    public final String a;
    public final Map b;

    public ld4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static n17 a(String str) {
        return new n17(str);
    }

    public static ld4 c(String str) {
        return new ld4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ld4) {
                ld4 ld4Var = (ld4) obj;
                if (this.a.equals(ld4Var.a) && this.b.equals(ld4Var.b)) {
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
