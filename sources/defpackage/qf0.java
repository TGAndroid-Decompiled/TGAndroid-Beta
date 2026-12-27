package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class qf0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(qf0.class, "notCompletedCount$volatile");
    public final xj3[] a;
    private volatile int notCompletedCount$volatile;

    public qf0(xj3[] xj3VarArr) {
        this.a = xj3VarArr;
        this.notCompletedCount$volatile = xj3VarArr.length;
    }
}
