package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class ur5 extends yec {
    public final yec b;
    public Object c;
    public yec d;

    public ur5(qr5 qr5Var) {
        super((byte) 0);
        he9 he9Var = qr5Var.e;
        bs5 bs5Var = he9Var.a;
        if (bs5Var == null) {
            bs5Var = he9Var.c();
            he9Var.a = bs5Var;
        }
        this.b = bs5Var.n();
        this.c = null;
        this.d = rx5.e;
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
            this.d = ((jr5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new kr5(obj, this.d.next());
    }
}
