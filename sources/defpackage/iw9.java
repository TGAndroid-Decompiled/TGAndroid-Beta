package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class iw9 implements m46, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(iw9.class, Object.class, "b");
    public volatile us4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        sh5 sh5Var = sh5.d;
        if (obj != sh5Var) {
            return obj;
        }
        us4 us4Var = this.a;
        if (us4Var != null) {
            Object invoke = us4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, sh5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != sh5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != sh5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
