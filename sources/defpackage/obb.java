package defpackage;

import java.util.List;
public final class obb implements qic {
    public final pbb a;
    public final boolean b;
    public final int c;
    public final List d;

    public obb(pbb pbbVar, boolean z, int i, List list) {
        this.a = pbbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override
    public final Object a(Object obj) {
        Integer num = (Integer) obj;
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
