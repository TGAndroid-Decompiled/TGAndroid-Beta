package defpackage;

import java.util.Collection;
import java.util.Map;
public final class up5 extends ip5 {
    public final pp5 b;

    public up5(pp5 pp5Var) {
        this.b = pp5Var;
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
    public final mcc iterator() {
        pp5 pp5Var = this.b;
        pp5Var.getClass();
        return new tp5(pp5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
