package defpackage;

import java.io.Serializable;
public final class tjb implements e46, Serializable {
    public us4 a;
    public volatile Object b;
    public final Object c;

    public tjb(us4 us4Var) {
        us4Var.getClass();
        this.a = us4Var;
        this.b = jh5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        jh5 jh5Var = jh5.d;
        if (obj2 != jh5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == jh5Var) {
                us4 us4Var = this.a;
                us4Var.getClass();
                obj = us4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != jh5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
