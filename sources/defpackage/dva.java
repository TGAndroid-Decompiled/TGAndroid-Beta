package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class dva implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final bva d;

    public dva(bva bvaVar) {
        this.d = bvaVar;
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
        bva bvaVar = this.d;
        if (i < bvaVar.a.size() || (!bvaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        bva bvaVar = this.d;
        if (i < bvaVar.a.size()) {
            return (Map.Entry) bvaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = bva.f;
            bva bvaVar = this.d;
            bvaVar.c();
            if (this.a < bvaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                bvaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        fpb.c("remove() was called before next()");
    }
}
