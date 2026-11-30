package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class av9 implements j36, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(av9.class, Object.class, "b");
    public volatile ps4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        og5 og5Var = og5.d;
        if (obj != og5Var) {
            return obj;
        }
        ps4 ps4Var = this.a;
        if (ps4Var != null) {
            Object invoke = ps4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, og5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != og5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != og5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
