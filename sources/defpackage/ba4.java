package defpackage;

import java.util.HashMap;
public final class ba4 extends hv9 {
    public final HashMap e = new HashMap();

    @Override
    public final ev9 h(Object obj) {
        return (ev9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
