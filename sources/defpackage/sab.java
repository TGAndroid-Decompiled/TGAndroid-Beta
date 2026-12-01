package defpackage;

import java.util.List;
public final class sab implements qhc {
    public final tab a;
    public final boolean b;
    public final int c;
    public final List d;

    public sab(tab tabVar, boolean z, int i, List list) {
        this.a = tabVar;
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
