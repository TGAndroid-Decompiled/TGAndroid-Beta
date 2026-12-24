package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class g16 extends fvc {
    public final fvc b;
    public Object c;
    public fvc d;

    public g16(c16 c16Var) {
        super((byte) 0);
        this.b = c16Var.e.entrySet().n();
        this.c = null;
        this.d = q76.e;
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
            this.d = ((w06) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new x06(obj, this.d.next());
    }
}
