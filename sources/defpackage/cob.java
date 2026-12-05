package defpackage;

import java.io.Serializable;
public final class cob implements o66, Serializable {
    public tu4 a;
    public volatile Object b;
    public final Object c;

    public cob(tu4 tu4Var) {
        tu4Var.getClass();
        this.a = tu4Var;
        this.b = tj5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        tj5 tj5Var = tj5.d;
        if (obj2 != tj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == tj5Var) {
                tu4 tu4Var = this.a;
                tu4Var.getClass();
                obj = tu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != tj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
