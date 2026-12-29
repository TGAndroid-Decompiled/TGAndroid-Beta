package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class kv5 extends s8f {
    public final s8f b;
    public Object c;
    public s8f d;

    public kv5(gv5 gv5Var) {
        super((byte) 0);
        this.b = gv5Var.e.entrySet().n();
        this.c = null;
        this.d = r16.e;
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
            this.d = ((av5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new bv5(obj, this.d.next());
    }
}
