package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class ob4 {
    public final String a;
    public final Map b;

    public ob4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static th2 a(String str) {
        return new th2(str);
    }

    public static ob4 c(String str) {
        return new ob4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ob4) {
                ob4 ob4Var = (ob4) obj;
                if (this.a.equals(ob4Var.a) && this.b.equals(ob4Var.b)) {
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
