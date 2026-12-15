package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class se4 {
    public final String a;
    public final Map b;

    public se4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static x37 a(String str) {
        return new x37(str);
    }

    public static se4 c(String str) {
        return new se4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof se4) {
                se4 se4Var = (se4) obj;
                if (this.a.equals(se4Var.a) && this.b.equals(se4Var.b)) {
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
