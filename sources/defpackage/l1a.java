package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class l1a implements u86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(l1a.class, Object.class, "b");
    public volatile ov4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        xl5 xl5Var = xl5.d;
        if (obj != xl5Var) {
            return obj;
        }
        ov4 ov4Var = this.a;
        if (ov4Var != null) {
            Object invoke = ov4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != xl5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != xl5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
