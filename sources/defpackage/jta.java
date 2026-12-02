package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class jta implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final hta d;

    public jta(hta htaVar) {
        this.d = htaVar;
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
        hta htaVar = this.d;
        if (i < htaVar.a.size() || (!htaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        hta htaVar = this.d;
        if (i < htaVar.a.size()) {
            return (Map.Entry) htaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = hta.f;
            hta htaVar = this.d;
            htaVar.c();
            if (this.a < htaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                htaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        knb.g("remove() was called before next()");
    }
}
