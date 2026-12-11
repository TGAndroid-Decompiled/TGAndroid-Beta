package defpackage;

import java.util.HashMap;
public final class fb4 extends c0a {
    public final HashMap e = new HashMap();

    @Override
    public final zz9 h(Object obj) {
        return (zz9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
