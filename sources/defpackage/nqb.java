package defpackage;

import java.io.Serializable;
public final class nqb implements u86, Serializable {
    public ov4 a;
    public volatile Object b;
    public final Object c;

    public nqb(ov4 ov4Var) {
        ov4Var.getClass();
        this.a = ov4Var;
        this.b = xl5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        xl5 xl5Var = xl5.d;
        if (obj2 != xl5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == xl5Var) {
                ov4 ov4Var = this.a;
                ov4Var.getClass();
                obj = ov4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != xl5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
