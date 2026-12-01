package defpackage;

import java.io.Serializable;
public final class slb implements j56, Serializable {
    public qt4 a;
    public volatile Object b;
    public final Object c;

    public slb(qt4 qt4Var) {
        qt4Var.getClass();
        this.a = qt4Var;
        this.b = pi5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        pi5 pi5Var = pi5.d;
        if (obj2 != pi5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == pi5Var) {
                qt4 qt4Var = this.a;
                qt4Var.getClass();
                obj = qt4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != pi5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
