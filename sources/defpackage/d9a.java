package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class d9a implements de6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(d9a.class, Object.class, "b");
    public volatile vz4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        ewe eweVar = ewe.c;
        if (obj != eweVar) {
            return obj;
        }
        vz4 vz4Var = this.a;
        if (vz4Var != null) {
            Object invoke = vz4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, eweVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != eweVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != ewe.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
