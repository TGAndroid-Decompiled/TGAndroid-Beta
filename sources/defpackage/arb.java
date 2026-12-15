package defpackage;

import java.io.Serializable;
public final class arb implements z86, Serializable {
    public tv4 a;
    public volatile Object b;
    public final Object c;

    public arb(tv4 tv4Var) {
        tv4Var.getClass();
        this.a = tv4Var;
        this.b = cm5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        cm5 cm5Var = cm5.d;
        if (obj2 != cm5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == cm5Var) {
                tv4 tv4Var = this.a;
                tv4Var.getClass();
                obj = tv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != cm5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
