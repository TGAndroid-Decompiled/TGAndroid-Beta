package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class ud4 {
    public final String a;
    public final Map b;

    public ud4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static y17 a(String str) {
        return new y17(str);
    }

    public static ud4 c(String str) {
        return new ud4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ud4) {
                ud4 ud4Var = (ud4) obj;
                if (this.a.equals(ud4Var.a) && this.b.equals(ud4Var.b)) {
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
