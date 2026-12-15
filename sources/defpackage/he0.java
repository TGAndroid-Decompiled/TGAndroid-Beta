package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class he0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(he0.class, "notCompletedCount$volatile");
    public final ng3[] a;
    private volatile int notCompletedCount$volatile;

    public he0(ng3[] ng3VarArr) {
        this.a = ng3VarArr;
        this.notCompletedCount$volatile = ng3VarArr.length;
    }
}
