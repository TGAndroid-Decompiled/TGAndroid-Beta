package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class jaa implements ef6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(jaa.class, Object.class, "b");
    public volatile u05 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        yhg yhgVar = yhg.c;
        if (obj != yhgVar) {
            return obj;
        }
        u05 u05Var = this.a;
        if (u05Var != null) {
            Object invoke = u05Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, yhgVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != yhgVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != yhg.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
