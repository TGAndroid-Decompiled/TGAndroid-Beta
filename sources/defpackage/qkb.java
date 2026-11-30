package defpackage;

import java.io.Serializable;
public final class qkb implements m46, Serializable {
    public us4 a;
    public volatile Object b;
    public final Object c;

    public qkb(us4 us4Var) {
        us4Var.getClass();
        this.a = us4Var;
        this.b = sh5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        sh5 sh5Var = sh5.d;
        if (obj2 != sh5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == sh5Var) {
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
        if (this.b != sh5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
