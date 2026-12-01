package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class pc4 {
    public final String a;
    public final Map b;

    public pc4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static t07 a(String str) {
        return new t07(str);
    }

    public static pc4 c(String str) {
        return new pc4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof pc4) {
                pc4 pc4Var = (pc4) obj;
                if (this.a.equals(pc4Var.a) && this.b.equals(pc4Var.b)) {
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
