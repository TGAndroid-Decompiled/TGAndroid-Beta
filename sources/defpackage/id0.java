package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class id0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(id0.class, "notCompletedCount$volatile");
    public final ye3[] a;
    private volatile int notCompletedCount$volatile;

    public id0(ye3[] ye3VarArr) {
        this.a = ye3VarArr;
        this.notCompletedCount$volatile = ye3VarArr.length;
    }
}
