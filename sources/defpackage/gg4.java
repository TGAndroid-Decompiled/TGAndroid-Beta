package defpackage;

import java.util.HashMap;
public final class gg4 extends gaa {
    public final HashMap e = new HashMap();

    @Override
    public final daa c(Object obj) {
        return (daa) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
