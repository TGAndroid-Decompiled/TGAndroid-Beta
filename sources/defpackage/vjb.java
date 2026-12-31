package defpackage;

import java.io.Serializable;
public final class vjb implements v56, Serializable {
    public fu4 a;
    public volatile Object b;
    public final Object c;

    public vjb(fu4 fu4Var) {
        fu4Var.getClass();
        this.a = fu4Var;
        this.b = ojh.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        ojh ojhVar = ojh.d;
        if (obj2 != ojhVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == ojhVar) {
                fu4 fu4Var = this.a;
                fu4Var.getClass();
                obj = fu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != ojh.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
