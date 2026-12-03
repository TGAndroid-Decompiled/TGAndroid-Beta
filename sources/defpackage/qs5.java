package defpackage;

import java.util.Collection;
import java.util.Map;
public final class qs5 extends es5 {
    public final ls5 b;

    public qs5(ls5 ls5Var) {
        this.b = ls5Var;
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
    public final vfc iterator() {
        ls5 ls5Var = this.b;
        ls5Var.getClass();
        return new ps5(ls5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
