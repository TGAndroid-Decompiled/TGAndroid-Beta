package defpackage;

import java.util.HashMap;
public final class rc4 extends k2a {
    public final HashMap e = new HashMap();

    @Override
    public final h2a c(Object obj) {
        return (h2a) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
