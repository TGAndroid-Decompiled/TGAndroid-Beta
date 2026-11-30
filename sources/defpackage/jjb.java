package defpackage;

import java.io.Serializable;
public final class jjb implements j36, Serializable {
    public ps4 a;
    public volatile Object b;
    public final Object c;

    public jjb(ps4 ps4Var) {
        ps4Var.getClass();
        this.a = ps4Var;
        this.b = og5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        og5 og5Var = og5.d;
        if (obj2 != og5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == og5Var) {
                ps4 ps4Var = this.a;
                ps4Var.getClass();
                obj = ps4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != og5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
