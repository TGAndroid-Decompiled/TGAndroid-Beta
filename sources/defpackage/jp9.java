package defpackage;

import java.util.Map;
public final class jp9 extends g06 {
    public final transient yz5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    public jp9(yz5 yz5Var, Object[] objArr, int i, int i2) {
        this.d = yz5Var;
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
        return f().g(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final xsc iterator() {
        return f().listIterator(0);
    }

    @Override
    public final uz5 r() {
        return new ip9(this);
    }

    @Override
    public final int size() {
        return this.h;
    }
}
