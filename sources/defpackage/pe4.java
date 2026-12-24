package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class pe4 {
    public final String a;
    public final Map b;

    public pe4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static a57 a(String str) {
        return new a57((byte) 26, (Object) str, false);
    }

    public static pe4 c(String str) {
        return new pe4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof pe4) {
                pe4 pe4Var = (pe4) obj;
                if (this.a.equals(pe4Var.a) && this.b.equals(pe4Var.b)) {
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
