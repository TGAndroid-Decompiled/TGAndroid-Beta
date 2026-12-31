package defpackage;

import java.util.HashMap;
public final class qa4 extends mw9 {
    public final HashMap e = new HashMap();

    @Override
    public final jw9 c(Object obj) {
        return (jw9) this.e.get(obj);
    }

    @Override
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
