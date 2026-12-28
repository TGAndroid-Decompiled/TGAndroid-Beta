package defpackage;

import java.util.HashMap;
public final class qc4 extends r0a {
    public final HashMap e = new HashMap();

    @Override
    public final o0a c(Object obj) {
        return (o0a) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
