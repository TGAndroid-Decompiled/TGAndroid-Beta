package defpackage;

import java.util.Collection;
import java.util.Map;
public final class vr5 extends jr5 {
    public final qr5 b;

    public vr5(qr5 qr5Var) {
        this.b = qr5Var;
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
    public final yec iterator() {
        qr5 qr5Var = this.b;
        qr5Var.getClass();
        return new ur5(qr5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}
