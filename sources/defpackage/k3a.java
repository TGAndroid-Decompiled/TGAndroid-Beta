package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class k3a implements l96, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(k3a.class, Object.class, "b");
    public volatile yv4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        nm5 nm5Var = nm5.d;
        if (obj != nm5Var) {
            return obj;
        }
        yv4 yv4Var = this.a;
        if (yv4Var != null) {
            Object invoke = yv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nm5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != nm5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != nm5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
