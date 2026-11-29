package defpackage;

import java.util.List;
public final class r8b implements sfc {
    public final s8b a;
    public final boolean b;
    public final int c;
    public final List d;

    public r8b(s8b s8bVar, boolean z, int i, List list) {
        this.a = s8bVar;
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
