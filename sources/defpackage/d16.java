package defpackage;

import java.util.Collection;
import java.util.Map;
public final class d16 extends s06 {
    public final y06 b;

    public d16(y06 y06Var) {
        this.b = y06Var;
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
    public final wtc iterator() {
        y06 y06Var = this.b;
        y06Var.getClass();
        return new c16(y06Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
