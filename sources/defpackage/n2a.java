package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class n2a implements g96, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(n2a.class, Object.class, "b");
    public volatile vw4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        ach achVar = ach.c;
        if (obj != achVar) {
            return obj;
        }
        vw4 vw4Var = this.a;
        if (vw4Var != null) {
            Object invoke = vw4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, achVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != achVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != ach.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
