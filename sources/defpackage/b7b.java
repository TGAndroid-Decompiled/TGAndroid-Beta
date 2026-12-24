package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class b7b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final z6b d;

    public b7b(z6b z6bVar) {
        this.d = z6bVar;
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
        z6b z6bVar = this.d;
        if (i < z6bVar.a.size() || (!z6bVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        z6b z6bVar = this.d;
        if (i < z6bVar.a.size()) {
            return (Map.Entry) z6bVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = z6b.f;
            z6b z6bVar = this.d;
            z6bVar.c();
            if (this.a < z6bVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                z6bVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        w5c.h("remove() was called before next()");
    }
}
