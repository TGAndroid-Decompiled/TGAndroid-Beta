package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class ns5 extends ufc {
    public final ufc b;
    public Object c;
    public ufc d;

    public ns5(js5 js5Var) {
        super((byte) 0);
        xe9 xe9Var = js5Var.e;
        us5 us5Var = xe9Var.a;
        if (us5Var == null) {
            us5Var = xe9Var.c();
            xe9Var.a = us5Var;
        }
        this.b = us5Var.n();
        this.c = null;
        this.d = ky5.e;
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
            this.d = ((cs5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ds5(obj, this.d.next());
    }
}
