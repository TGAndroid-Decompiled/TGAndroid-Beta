package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class qc4 {
    public final String a;
    public final Map b;

    public qc4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static u07 a(String str) {
        return new u07(str);
    }

    public static qc4 c(String str) {
        return new qc4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qc4) {
                qc4 qc4Var = (qc4) obj;
                if (this.a.equals(qc4Var.a) && this.b.equals(qc4Var.b)) {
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
