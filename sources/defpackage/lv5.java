package defpackage;

import java.util.Collection;
import java.util.Map;
public final class lv5 extends av5 {
    public final gv5 b;

    public lv5(gv5 gv5Var) {
        this.b = gv5Var;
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
    public final s8f iterator() {
        gv5 gv5Var = this.b;
        gv5Var.getClass();
        return new kv5(gv5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
