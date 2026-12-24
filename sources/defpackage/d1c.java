package defpackage;

import java.io.Serializable;
public final class d1c implements mf6, Serializable {
    public a15 a;
    public volatile Object b;
    public final Object c;

    public d1c(a15 a15Var) {
        a15Var.getClass();
        this.a = a15Var;
        this.b = sye.c;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        sye syeVar = sye.c;
        if (obj2 != syeVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == syeVar) {
                a15 a15Var = this.a;
                a15Var.getClass();
                obj = a15Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != sye.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
