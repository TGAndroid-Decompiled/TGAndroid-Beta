package defpackage;

import java.util.HashMap;
public final class ng4 extends oaa {
    public final HashMap e = new HashMap();

    @Override
    public final laa c(Object obj) {
        return (laa) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
