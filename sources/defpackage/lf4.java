package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class lf4 {
    public final String a;
    public final Map b;

    public lf4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static kf4 a(String str) {
        return new kf4(str, (byte) 0);
    }

    public static lf4 c(String str) {
        return new lf4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lf4) {
                lf4 lf4Var = (lf4) obj;
                if (this.a.equals(lf4Var.a) && this.b.equals(lf4Var.b)) {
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
