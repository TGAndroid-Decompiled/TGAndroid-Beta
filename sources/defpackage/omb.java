package defpackage;

import java.io.Serializable;
public final class omb implements d66, Serializable {
    public ju4 a;
    public volatile Object b;
    public final Object c;

    public omb(ju4 ju4Var) {
        ju4Var.getClass();
        this.a = ju4Var;
        this.b = jj5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        jj5 jj5Var = jj5.d;
        if (obj2 != jj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == jj5Var) {
                ju4 ju4Var = this.a;
                ju4Var.getClass();
                obj = ju4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != jj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
