package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class r1a implements z86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(r1a.class, Object.class, "b");
    public volatile tv4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        cm5 cm5Var = cm5.d;
        if (obj != cm5Var) {
            return obj;
        }
        tv4 tv4Var = this.a;
        if (tv4Var != null) {
            Object invoke = tv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cm5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != cm5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != cm5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
