package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class ub4 {
    public final String a;
    public final Map b;

    public ub4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static uh2 a(String str) {
        return new uh2(str);
    }

    public static ub4 c(String str) {
        return new ub4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ub4) {
                ub4 ub4Var = (ub4) obj;
                if (this.a.equals(ub4Var.a) && this.b.equals(ub4Var.b)) {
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
