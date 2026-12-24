package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class he0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(he0.class, "notCompletedCount$volatile");
    public final kg3[] a;
    private volatile int notCompletedCount$volatile;

    public he0(kg3[] kg3VarArr) {
        this.a = kg3VarArr;
        this.notCompletedCount$volatile = kg3VarArr.length;
    }
}
