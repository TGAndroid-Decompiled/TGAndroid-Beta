package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class vb4 {
    public final String a;
    public final Map b;

    public vb4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static nz6 a(String str) {
        return new nz6(str);
    }

    public static vb4 c(String str) {
        return new vb4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vb4) {
                vb4 vb4Var = (vb4) obj;
                if (this.a.equals(vb4Var.a) && this.b.equals(vb4Var.b)) {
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
