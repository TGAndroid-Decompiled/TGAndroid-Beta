package defpackage;

import java.util.Collection;
import java.util.Map;
public final class iu5 extends wt5 {
    public final du5 b;

    public iu5(du5 du5Var) {
        this.b = du5Var;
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
    public final lic iterator() {
        du5 du5Var = this.b;
        du5Var.getClass();
        return new hu5(du5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
