package defpackage;

import java.util.Collection;
import java.util.Map;
public final class ev5 extends su5 {
    public final zu5 b;

    public ev5(zu5 zu5Var) {
        this.b = zu5Var;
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
    public final bkc iterator() {
        zu5 zu5Var = this.b;
        zu5Var.getClass();
        return new dv5(zu5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
