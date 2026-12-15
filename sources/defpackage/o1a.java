package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class o1a implements w86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(o1a.class, Object.class, "b");
    public volatile qv4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        zl5 zl5Var = zl5.d;
        if (obj != zl5Var) {
            return obj;
        }
        qv4 qv4Var = this.a;
        if (qv4Var != null) {
            Object invoke = qv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, zl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != zl5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != zl5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
