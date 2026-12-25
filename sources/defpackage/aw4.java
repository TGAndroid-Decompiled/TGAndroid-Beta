package defpackage;

import java.util.Iterator;
public final class aw4 extends bw4 {
    public final Iterable[] a;

    public aw4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override
    public final Iterator iterator() {
        zv4 zv4Var = new zv4(this, this.a.length);
        ?? obj = new Object();
        obj.b = n76.e;
        obj.c = zv4Var;
        return obj;
    }
}
