package defpackage;

import java.util.HashMap;
public final class vb4 extends l1a {
    public final HashMap e = new HashMap();

    @Override
    public final i1a h(Object obj) {
        return (i1a) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
