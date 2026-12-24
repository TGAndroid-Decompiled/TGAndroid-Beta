package defpackage;

import java.util.List;
public final class qhb implements dqc {
    public final rhb a;
    public final boolean b;
    public final int c;
    public final List d;

    public qhb(rhb rhbVar, boolean z, int i, List list) {
        this.a = rhbVar;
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
