package defpackage;

import java.io.Serializable;
public final class gtb implements l96, Serializable {
    public yv4 a;
    public volatile Object b;
    public final Object c;

    public gtb(yv4 yv4Var) {
        yv4Var.getClass();
        this.a = yv4Var;
        this.b = nm5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        nm5 nm5Var = nm5.d;
        if (obj2 != nm5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == nm5Var) {
                yv4 yv4Var = this.a;
                yv4Var.getClass();
                obj = yv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != nm5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
