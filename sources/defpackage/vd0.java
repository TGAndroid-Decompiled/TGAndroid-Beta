package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class vd0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(vd0.class, "notCompletedCount$volatile");
    public final rf3[] a;
    private volatile int notCompletedCount$volatile;

    public vd0(rf3[] rf3VarArr) {
        this.a = rf3VarArr;
        this.notCompletedCount$volatile = rf3VarArr.length;
    }
}
