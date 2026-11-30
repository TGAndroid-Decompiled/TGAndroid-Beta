package defpackage;

import java.util.HashMap;
public final class j94 extends fw9 {
    public final HashMap e = new HashMap();

    @Override
    public final cw9 h(Object obj) {
        return (cw9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
