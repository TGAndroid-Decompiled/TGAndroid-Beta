package defpackage;

import java.util.Collection;
import java.util.Map;
public final class qq5 extends eq5 {
    public final lq5 b;

    public qq5(lq5 lq5Var) {
        this.b = lq5Var;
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
    public final xcc iterator() {
        lq5 lq5Var = this.b;
        lq5Var.getClass();
        return new pq5(lq5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
