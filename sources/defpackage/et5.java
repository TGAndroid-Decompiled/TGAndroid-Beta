package defpackage;

import java.util.Collection;
import java.util.Map;
public final class et5 extends ss5 {
    public final zs5 b;

    public et5(zs5 zs5Var) {
        this.b = zs5Var;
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
    public final rhc iterator() {
        zs5 zs5Var = this.b;
        zs5Var.getClass();
        return new dt5(zs5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
