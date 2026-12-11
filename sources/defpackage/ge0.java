package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ge0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ge0.class, "notCompletedCount$volatile");
    public final ag3[] a;
    private volatile int notCompletedCount$volatile;

    public ge0(ag3[] ag3VarArr) {
        this.a = ag3VarArr;
        this.notCompletedCount$volatile = ag3VarArr.length;
    }
}
