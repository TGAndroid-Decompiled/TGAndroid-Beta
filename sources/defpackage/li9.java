package defpackage;

import java.util.Map;
public final class li9 extends lv5 {
    public final transient dv5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    public li9(dv5 dv5Var, Object[] objArr, int i, int i2) {
        this.d = dv5Var;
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
        return h().i(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final dkc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final zu5 r() {
        return new ki9(this);
    }

    @Override
    public final int size() {
        return this.h;
    }
}
