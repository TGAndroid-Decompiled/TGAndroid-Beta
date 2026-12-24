package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class raa implements mf6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(raa.class, Object.class, "b");
    public volatile a15 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        sye syeVar = sye.c;
        if (obj != syeVar) {
            return obj;
        }
        a15 a15Var = this.a;
        if (a15Var != null) {
            Object invoke = a15Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, syeVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != syeVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != sye.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
