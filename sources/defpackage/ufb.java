package defpackage;

import java.util.List;
public final class ufb implements anc {
    public final vfb a;
    public final boolean b;
    public final int c;
    public final List d;

    public ufb(vfb vfbVar, boolean z, int i, List list) {
        this.a = vfbVar;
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
