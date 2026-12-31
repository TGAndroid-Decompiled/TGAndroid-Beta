package defpackage;

import java.util.Collection;
import java.util.Map;
public final class bs5 extends rr5 {
    public final wr5 b;

    public bs5(wr5 wr5Var) {
        this.b = wr5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Collection collection = (Collection) this.b.a().get(key);
            if (collection != null && collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final vgf iterator() {
        wr5 wr5Var = this.b;
        wr5Var.getClass();
        return new as5(wr5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
