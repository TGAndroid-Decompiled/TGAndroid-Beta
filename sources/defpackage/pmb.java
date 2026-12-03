package defpackage;

import java.io.Serializable;
public final class pmb implements f66, Serializable {
    public lu4 a;
    public volatile Object b;
    public final Object c;

    public pmb(lu4 lu4Var) {
        lu4Var.getClass();
        this.a = lu4Var;
        this.b = lj5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        lj5 lj5Var = lj5.d;
        if (obj2 != lj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == lj5Var) {
                lu4 lu4Var = this.a;
                lu4Var.getClass();
                obj = lu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != lj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
