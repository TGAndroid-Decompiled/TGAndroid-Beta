package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class uva implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final sva d;

    public uva(sva svaVar) {
        this.d = svaVar;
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
        sva svaVar = this.d;
        if (i < svaVar.a.size() || (!svaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        sva svaVar = this.d;
        if (i < svaVar.a.size()) {
            return (Map.Entry) svaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = sva.f;
            sva svaVar = this.d;
            svaVar.c();
            if (this.a < svaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                svaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        xpb.d("remove() was called before next()");
    }
}
