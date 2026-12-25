package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class c16 extends wtc {
    public final wtc b;
    public Object c;
    public wtc d;

    public c16(y06 y06Var) {
        super((byte) 0);
        this.b = y06Var.e.entrySet().n();
        this.c = null;
        this.d = n76.e;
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
            this.d = ((s06) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new t06(obj, this.d.next());
    }
}
