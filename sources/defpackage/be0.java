package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class be0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(be0.class, "notCompletedCount$volatile");
    public final xf3[] a;
    private volatile int notCompletedCount$volatile;

    public be0(xf3[] xf3VarArr) {
        this.a = xf3VarArr;
        this.notCompletedCount$volatile = xf3VarArr.length;
    }
}
