package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class se0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(se0.class, "notCompletedCount$volatile");
    public final mf3[] a;
    private volatile int notCompletedCount$volatile;

    public se0(mf3[] mf3VarArr) {
        this.a = mf3VarArr;
        this.notCompletedCount$volatile = mf3VarArr.length;
    }
}
