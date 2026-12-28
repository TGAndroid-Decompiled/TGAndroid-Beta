package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class u0a implements c96, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(u0a.class, Object.class, "b");
    public volatile uw4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        g8h g8hVar = g8h.c;
        if (obj != g8hVar) {
            return obj;
        }
        uw4 uw4Var = this.a;
        if (uw4Var != null) {
            Object invoke = uw4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, g8hVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != g8hVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != g8h.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
