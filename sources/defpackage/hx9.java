package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class hx9 implements j56, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(hx9.class, Object.class, "b");
    public volatile qt4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        pi5 pi5Var = pi5.d;
        if (obj != pi5Var) {
            return obj;
        }
        qt4 qt4Var = this.a;
        if (qt4Var != null) {
            Object invoke = qt4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pi5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != pi5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != pi5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
