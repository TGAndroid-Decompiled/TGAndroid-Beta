package defpackage;

import java.util.Collection;
import java.util.Map;
public final class rv5 extends fv5 {
    public final mv5 b;

    public rv5(mv5 mv5Var) {
        this.b = mv5Var;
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
    public final xmc iterator() {
        mv5 mv5Var = this.b;
        mv5Var.getClass();
        return new qv5(mv5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
