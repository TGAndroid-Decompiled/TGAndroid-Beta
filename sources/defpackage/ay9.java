package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class ay9 implements d66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ay9.class, Object.class, "b");
    public volatile ju4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        jj5 jj5Var = jj5.d;
        if (obj != jj5Var) {
            return obj;
        }
        ju4 ju4Var = this.a;
        if (ju4Var != null) {
            Object invoke = ju4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jj5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != jj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
