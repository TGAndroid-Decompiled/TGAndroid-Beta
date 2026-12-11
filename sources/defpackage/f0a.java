package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class f0a implements y76, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(f0a.class, Object.class, "b");
    public volatile bv4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        cl5 cl5Var = cl5.d;
        if (obj != cl5Var) {
            return obj;
        }
        bv4 bv4Var = this.a;
        if (bv4Var != null) {
            Object invoke = bv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != cl5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != cl5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
