package defpackage;

import java.util.HashMap;
public final class gb4 extends l0a {
    public final HashMap e = new HashMap();

    @Override
    public final i0a h(Object obj) {
        return (i0a) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
