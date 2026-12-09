package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ge0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ge0.class, "notCompletedCount$volatile");
    public final bg3[] a;
    private volatile int notCompletedCount$volatile;

    public ge0(bg3[] bg3VarArr) {
        this.a = bg3VarArr;
        this.notCompletedCount$volatile = bg3VarArr.length;
    }
}
