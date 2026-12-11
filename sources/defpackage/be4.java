package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class be4 {
    public final String a;
    public final Map b;

    public be4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static w27 a(String str) {
        return new w27(str);
    }

    public static be4 c(String str) {
        return new be4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof be4) {
                be4 be4Var = (be4) obj;
                if (this.a.equals(be4Var.a) && this.b.equals(be4Var.b)) {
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
