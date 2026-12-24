package defpackage;

import java.util.Map;
public final class ik9 extends xv5 {
    public final transient pv5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    public ik9(pv5 pv5Var, Object[] objArr, int i, int i2) {
        this.d = pv5Var;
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
    public final int i(int i, Object[] objArr) {
        return c().i(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final xmc iterator() {
        return c().listIterator(0);
    }

    @Override
    public final lv5 r() {
        return new hk9(this);
    }

    @Override
    public final int size() {
        return this.h;
    }
}
