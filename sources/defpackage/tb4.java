package defpackage;

import java.util.HashMap;
public final class tb4 extends i1a {
    public final HashMap e = new HashMap();

    @Override
    public final f1a h(Object obj) {
        return (f1a) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
