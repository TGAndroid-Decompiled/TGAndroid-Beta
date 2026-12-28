package defpackage;

import java.util.Collection;
import java.util.Map;
public final class jv5 extends yu5 {
    public final ev5 b;

    public jv5(ev5 ev5Var) {
        this.b = ev5Var;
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
    public final b5f iterator() {
        ev5 ev5Var = this.b;
        ev5Var.getClass();
        return new iv5(ev5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
