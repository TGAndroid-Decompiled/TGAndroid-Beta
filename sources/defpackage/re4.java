package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class re4 {
    public final String a;
    public final Map b;

    public re4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static u37 a(String str) {
        return new u37(str);
    }

    public static re4 c(String str) {
        return new re4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof re4) {
                re4 re4Var = (re4) obj;
                if (this.a.equals(re4Var.a) && this.b.equals(re4Var.b)) {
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
