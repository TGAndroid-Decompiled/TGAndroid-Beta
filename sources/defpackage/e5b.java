package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class e5b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final c5b d;

    public e5b(c5b c5bVar) {
        this.d = c5bVar;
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
        c5b c5bVar = this.d;
        if (i < c5bVar.a.size() || (!c5bVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        c5b c5bVar = this.d;
        if (i < c5bVar.a.size()) {
            return (Map.Entry) c5bVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = c5b.f;
            c5b c5bVar = this.d;
            c5bVar.c();
            if (this.a < c5bVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                c5bVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        wzb.b("remove() was called before next()");
    }
}
