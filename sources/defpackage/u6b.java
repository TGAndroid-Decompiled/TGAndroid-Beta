package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class u6b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final s6b d;

    public u6b(s6b s6bVar) {
        this.d = s6bVar;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it == null) {
            Iterator it2 = this.d.b.entrySet().iterator();
            this.c = it2;
            return it2;
        }
        return it;
    }

    @Override
    public final boolean hasNext() {
        int i = this.a + 1;
        s6b s6bVar = this.d;
        if (i < s6bVar.a.size() || (!s6bVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        s6b s6bVar = this.d;
        if (i < s6bVar.a.size()) {
            return (Map.Entry) s6bVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = s6b.f;
            s6b s6bVar = this.d;
            s6bVar.c();
            if (this.a < s6bVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                s6bVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        dld.b("remove() was called before next()");
    }
}
