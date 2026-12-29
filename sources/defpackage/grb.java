package defpackage;

import java.io.Serializable;
public final class grb implements g96, Serializable {
    public vw4 a;
    public volatile Object b;
    public final Object c;

    public grb(vw4 vw4Var) {
        vw4Var.getClass();
        this.a = vw4Var;
        this.b = ach.c;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        ach achVar = ach.c;
        if (obj2 != achVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == achVar) {
                vw4 vw4Var = this.a;
                vw4Var.getClass();
                obj = vw4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != ach.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
