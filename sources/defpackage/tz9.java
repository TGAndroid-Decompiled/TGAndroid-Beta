package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class tz9 implements t66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(tz9.class, Object.class, "b");
    public volatile yu4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        zj5 zj5Var = zj5.d;
        if (obj != zj5Var) {
            return obj;
        }
        yu4 yu4Var = this.a;
        if (yu4Var != null) {
            Object invoke = yu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, zj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != zj5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != zj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
