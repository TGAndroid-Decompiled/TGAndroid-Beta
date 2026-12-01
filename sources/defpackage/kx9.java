package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class kx9 implements k56, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(kx9.class, Object.class, "b");
    public volatile rt4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        qi5 qi5Var = qi5.d;
        if (obj != qi5Var) {
            return obj;
        }
        rt4 rt4Var = this.a;
        if (rt4Var != null) {
            Object invoke = rt4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, qi5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != qi5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != qi5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
