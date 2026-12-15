package defpackage;

import java.util.Collection;
import java.util.Map;
public final class cv5 extends qu5 {
    public final xu5 b;

    public cv5(xu5 xu5Var) {
        this.b = xu5Var;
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
    public final ujc iterator() {
        xu5 xu5Var = this.b;
        xu5Var.getClass();
        return new bv5(xu5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
