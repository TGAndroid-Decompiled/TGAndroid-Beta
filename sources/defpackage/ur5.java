package defpackage;

import java.util.Collection;
import java.util.Map;
public final class ur5 extends ir5 {
    public final pr5 b;

    public ur5(pr5 pr5Var) {
        this.b = pr5Var;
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
    public final vec iterator() {
        pr5 pr5Var = this.b;
        pr5Var.getClass();
        return new tr5(pr5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
