package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
import java.util.Map;
public final class as5 extends vgf {
    public final vgf b;
    public Object c;
    public vgf d;

    public as5(wr5 wr5Var) {
        super((byte) 0);
        this.b = wr5Var.e.entrySet().n();
        this.c = null;
        this.d = gy5.e;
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
            this.d = ((rr5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.d.next());
    }
}
