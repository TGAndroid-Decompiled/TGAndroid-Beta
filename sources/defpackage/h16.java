package defpackage;

import java.util.Collection;
import java.util.Map;
public final class h16 extends w06 {
    public final c16 b;

    public h16(c16 c16Var) {
        this.b = c16Var;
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
    public final fvc iterator() {
        c16 c16Var = this.b;
        c16Var.getClass();
        return new g16(c16Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
