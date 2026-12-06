package defpackage;

import java.util.List;
public final class ndb implements nkc {
    public final odb a;
    public final boolean b;
    public final int c;
    public final List d;

    public ndb(odb odbVar, boolean z, int i, List list) {
        this.a = odbVar;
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
