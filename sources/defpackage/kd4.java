package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class kd4 {
    public final String a;
    public final Map b;

    public kd4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static m17 a(String str) {
        return new m17(str);
    }

    public static kd4 c(String str) {
        return new kd4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kd4) {
                kd4 kd4Var = (kd4) obj;
                if (this.a.equals(kd4Var.a) && this.b.equals(kd4Var.b)) {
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
