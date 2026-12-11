package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class tgf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, mif mifVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(mifVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(mifVar) != obj && atomicReferenceFieldUpdater.get(mifVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
