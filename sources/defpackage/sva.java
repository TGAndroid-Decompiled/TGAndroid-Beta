package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class sva implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final qva d;

    public sva(qva qvaVar) {
        this.d = qvaVar;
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
        qva qvaVar = this.d;
        if (i < qvaVar.a.size() || (!qvaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        qva qvaVar = this.d;
        if (i < qvaVar.a.size()) {
            return (Map.Entry) qvaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = qva.f;
            qva qvaVar = this.d;
            qvaVar.c();
            if (this.a < qvaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                qvaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        vce.b("remove() was called before next()");
    }
}
