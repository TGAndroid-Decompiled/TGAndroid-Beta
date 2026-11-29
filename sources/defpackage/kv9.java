package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class kv9 implements e46, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(kv9.class, Object.class, "b");
    public volatile us4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        jh5 jh5Var = jh5.d;
        if (obj != jh5Var) {
            return obj;
        }
        us4 us4Var = this.a;
        if (us4Var != null) {
            Object invoke = us4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jh5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jh5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != jh5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
