package defpackage;

import java.util.Collection;
import java.util.Map;
public final class os5 extends cs5 {
    public final js5 b;

    public os5(js5 js5Var) {
        this.b = js5Var;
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
    public final ufc iterator() {
        js5 js5Var = this.b;
        js5Var.getClass();
        return new ns5(js5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
