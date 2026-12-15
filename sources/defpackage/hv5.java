package defpackage;

import java.util.Collection;
import java.util.Map;
public final class hv5 extends vu5 {
    public final cv5 b;

    public hv5(cv5 cv5Var) {
        this.b = cv5Var;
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
    public final fkc iterator() {
        cv5 cv5Var = this.b;
        cv5Var.getClass();
        return new gv5(cv5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
