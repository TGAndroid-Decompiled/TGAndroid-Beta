package defpackage;

import java.util.List;
public final class epb implements rhe {
    public final fpb a;
    public final boolean b;
    public final int c;
    public final List d;

    public epb(fpb fpbVar, boolean z, int i, List list) {
        this.a = fpbVar;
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
