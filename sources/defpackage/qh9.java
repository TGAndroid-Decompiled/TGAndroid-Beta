package defpackage;

import java.util.Map;
public final class qh9 extends pv5 {
    public final transient hv5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    public qh9(hv5 hv5Var, Object[] objArr, int i, int i2) {
        this.d = hv5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final b5f iterator() {
        return c().listIterator(0);
    }

    @Override
    public final dv5 r() {
        return new ph9(this);
    }

    @Override
    public final int size() {
        return this.h;
    }
}
