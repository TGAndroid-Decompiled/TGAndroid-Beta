package defpackage;

import java.io.Serializable;
public final class kob implements t66, Serializable {
    public yu4 a;
    public volatile Object b;
    public final Object c;

    public kob(yu4 yu4Var) {
        yu4Var.getClass();
        this.a = yu4Var;
        this.b = zj5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        zj5 zj5Var = zj5.d;
        if (obj2 != zj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == zj5Var) {
                yu4 yu4Var = this.a;
                yu4Var.getClass();
                obj = yu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != zj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
