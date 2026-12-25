package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class sf0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(sf0.class, "notCompletedCount$volatile");
    public final ek3[] a;
    private volatile int notCompletedCount$volatile;

    public sf0(ek3[] ek3VarArr) {
        this.a = ek3VarArr;
        this.notCompletedCount$volatile = ek3VarArr.length;
    }
}
