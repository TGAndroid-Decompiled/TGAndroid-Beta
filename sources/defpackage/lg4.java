package defpackage;

import java.util.HashMap;
public final class lg4 extends o9a {
    public final HashMap e = new HashMap();

    @Override
    public final l9a c(Object obj) {
        return (l9a) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
