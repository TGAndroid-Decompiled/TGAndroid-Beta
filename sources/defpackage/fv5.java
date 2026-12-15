package defpackage;

import java.util.Collection;
import java.util.Map;
public final class fv5 extends tu5 {
    public final av5 b;

    public fv5(av5 av5Var) {
        this.b = av5Var;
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
    public final dkc iterator() {
        av5 av5Var = this.b;
        av5Var.getClass();
        return new ev5(av5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
