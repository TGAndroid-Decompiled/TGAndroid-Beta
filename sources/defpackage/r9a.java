package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class r9a implements jf6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(r9a.class, Object.class, "b");
    public volatile y05 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        jxe jxeVar = jxe.c;
        if (obj != jxeVar) {
            return obj;
        }
        y05 y05Var = this.a;
        if (y05Var != null) {
            Object invoke = y05Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jxeVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jxeVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != jxe.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
