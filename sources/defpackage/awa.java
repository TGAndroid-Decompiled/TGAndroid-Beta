package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class awa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final yva d;

    public awa(yva yvaVar) {
        this.d = yvaVar;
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
        yva yvaVar = this.d;
        if (i < yvaVar.a.size() || (!yvaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        yva yvaVar = this.d;
        if (i < yvaVar.a.size()) {
            return (Map.Entry) yvaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = yva.f;
            yva yvaVar = this.d;
            yvaVar.c();
            if (this.a < yvaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                yvaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        bqb.d("remove() was called before next()");
    }
}
