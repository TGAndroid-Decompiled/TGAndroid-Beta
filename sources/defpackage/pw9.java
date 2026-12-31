package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class pw9 implements v56, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(pw9.class, Object.class, "b");
    public volatile fu4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        ojh ojhVar = ojh.d;
        if (obj != ojhVar) {
            return obj;
        }
        fu4 fu4Var = this.a;
        if (fu4Var != null) {
            Object invoke = fu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ojhVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != ojhVar) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != ojh.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
