package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class by9 implements e66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(by9.class, Object.class, "b");
    public volatile ku4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        kj5 kj5Var = kj5.d;
        if (obj != kj5Var) {
            return obj;
        }
        ku4 ku4Var = this.a;
        if (ku4Var != null) {
            Object invoke = ku4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, kj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != kj5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != kj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
