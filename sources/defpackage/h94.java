package defpackage;

import java.util.HashMap;
public final class h94 extends xu9 {
    public final HashMap e = new HashMap();

    @Override
    public final uu9 h(Object obj) {
        return (uu9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
