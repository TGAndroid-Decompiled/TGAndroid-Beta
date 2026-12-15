package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class ev5 extends dkc {
    public final dkc b;
    public Object c;
    public dkc d;

    public ev5(av5 av5Var) {
        super((byte) 0);
        oi9 oi9Var = av5Var.e;
        lv5 lv5Var = oi9Var.a;
        if (lv5Var == null) {
            lv5Var = oi9Var.c();
            oi9Var.a = lv5Var;
        }
        this.b = lv5Var.n();
        this.c = null;
        this.d = c16.e;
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
            this.d = ((tu5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new uu5(obj, this.d.next());
    }
}
