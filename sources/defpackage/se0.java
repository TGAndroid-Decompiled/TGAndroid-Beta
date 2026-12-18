package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class se0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(se0.class, "notCompletedCount$volatile");
    public final bj3[] a;
    private volatile int notCompletedCount$volatile;

    public se0(bj3[] bj3VarArr) {
        this.a = bj3VarArr;
        this.notCompletedCount$volatile = bj3VarArr.length;
    }
}
