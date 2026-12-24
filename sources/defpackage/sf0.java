package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class sf0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(sf0.class, "notCompletedCount$volatile");
    public final gk3[] a;
    private volatile int notCompletedCount$volatile;

    public sf0(gk3[] gk3VarArr) {
        this.a = gk3VarArr;
        this.notCompletedCount$volatile = gk3VarArr.length;
    }
}
