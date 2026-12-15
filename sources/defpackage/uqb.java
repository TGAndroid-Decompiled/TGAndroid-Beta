package defpackage;

import java.io.Serializable;
public final class uqb implements w86, Serializable {
    public qv4 a;
    public volatile Object b;
    public final Object c;

    public uqb(qv4 qv4Var) {
        qv4Var.getClass();
        this.a = qv4Var;
        this.b = zl5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        zl5 zl5Var = zl5.d;
        if (obj2 != zl5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == zl5Var) {
                qv4 qv4Var = this.a;
                qv4Var.getClass();
                obj = qv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != zl5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
