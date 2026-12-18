package defpackage;

import java.io.Serializable;
public final class ou9 extends f98 implements Serializable {
    public final f98 a;

    public ou9(f98 f98Var) {
        this.a = f98Var;
    }

    @Override
    public final f98 a() {
        return this.a;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ou9) {
            return this.a.equals(((ou9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a + ".reverse()";
    }
}
