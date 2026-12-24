package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class jj4 {
    public final String a;
    public final Map b;

    public jj4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static bm2 a(String str) {
        return new bm2(str);
    }

    public static jj4 c(String str) {
        return new jj4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jj4) {
                jj4 jj4Var = (jj4) obj;
                if (this.a.equals(jj4Var.a) && this.b.equals(jj4Var.b)) {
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
