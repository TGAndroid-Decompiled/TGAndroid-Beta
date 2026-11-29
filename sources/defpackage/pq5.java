package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class pq5 extends xcc {
    public final xcc b;
    public Object c;
    public xcc d;

    public pq5(lq5 lq5Var) {
        super((byte) 0);
        gc9 gc9Var = lq5Var.e;
        wq5 wq5Var = gc9Var.a;
        if (wq5Var == null) {
            wq5Var = gc9Var.c();
            gc9Var.a = wq5Var;
        }
        this.b = wq5Var.n();
        this.c = null;
        this.d = kw5.e;
    }

    @Override
    public final boolean hasNext() {
        if (!this.d.hasNext() && !this.b.hasNext()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((eq5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new fq5(obj, this.d.next());
    }
}
