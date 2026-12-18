package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class fi4 {
    public final String a;
    public final Map b;

    public fi4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static o97 a(String str) {
        ?? obj = new Object();
        obj.b = null;
        obj.a = str;
        return obj;
    }

    public static fi4 c(String str) {
        return new fi4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fi4) {
                fi4 fi4Var = (fi4) obj;
                if (this.a.equals(fi4Var.a) && this.b.equals(fi4Var.b)) {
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
