package defpackage;

import java.util.HashMap;
public final class ea4 extends ix9 {
    public final HashMap e = new HashMap();

    @Override
    public final fx9 h(Object obj) {
        return (fx9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
