package defpackage;

import java.util.List;
public final class vdb implements e8f {
    public final wdb a;
    public final boolean b;
    public final int c;
    public final List d;

    public vdb(wdb wdbVar, boolean z, int i, List list) {
        this.a = wdbVar;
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
