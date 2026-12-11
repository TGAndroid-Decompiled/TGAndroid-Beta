package defpackage;

import java.util.Collection;
import java.util.Map;
public final class hu5 extends vt5 {
    public final cu5 b;

    public hu5(cu5 cu5Var) {
        this.b = cu5Var;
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
    public final bic iterator() {
        cu5 cu5Var = this.b;
        cu5Var.getClass();
        return new gu5(cu5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
