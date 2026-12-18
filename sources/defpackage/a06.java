package defpackage;

import java.util.Collection;
import java.util.Map;
public final class a06 extends pz5 {
    public final vz5 b;

    public a06(vz5 vz5Var) {
        this.b = vz5Var;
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
    public final xsc iterator() {
        vz5 vz5Var = this.b;
        vz5Var.getClass();
        return new zz5(vz5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
