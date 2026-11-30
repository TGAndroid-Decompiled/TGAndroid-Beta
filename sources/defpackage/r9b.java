package defpackage;

import java.util.List;
public final class r9b implements ogc {
    public final s9b a;
    public final boolean b;
    public final int c;
    public final List d;

    public r9b(s9b s9bVar, boolean z, int i, List list) {
        this.a = s9bVar;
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
