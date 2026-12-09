package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class ce4 {
    public final String a;
    public final Map b;

    public ce4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static i37 a(String str) {
        return new i37(str);
    }

    public static ce4 c(String str) {
        return new ce4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ce4) {
                ce4 ce4Var = (ce4) obj;
                if (this.a.equals(ce4Var.a) && this.b.equals(ce4Var.b)) {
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
