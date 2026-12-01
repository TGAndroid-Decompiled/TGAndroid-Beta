package defpackage;

import java.util.HashMap;
public final class fa4 extends hx9 {
    public final HashMap e = new HashMap();

    @Override
    public final ex9 h(Object obj) {
        return (ex9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
