package defpackage;

import java.util.HashMap;
public final class jf4 extends a9a {
    public final HashMap e = new HashMap();

    @Override
    public final x8a f(Object obj) {
        return (x8a) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
