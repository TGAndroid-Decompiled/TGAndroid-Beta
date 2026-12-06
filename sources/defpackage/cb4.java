package defpackage;

import java.util.HashMap;
public final class cb4 extends qz9 {
    public final HashMap e = new HashMap();

    @Override
    public final nz9 h(Object obj) {
        return (nz9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
