package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class dv5 extends bkc {
    public final bkc b;
    public Object c;
    public bkc d;

    public dv5(zu5 zu5Var) {
        super((byte) 0);
        ni9 ni9Var = zu5Var.e;
        kv5 kv5Var = ni9Var.a;
        if (kv5Var == null) {
            kv5Var = ni9Var.c();
            ni9Var.a = kv5Var;
        }
        this.b = kv5Var.n();
        this.c = null;
        this.d = b16.e;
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
            this.d = ((su5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new tu5(obj, this.d.next());
    }
}
