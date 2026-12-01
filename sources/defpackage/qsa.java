package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class qsa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final osa d;

    public qsa(osa osaVar) {
        this.d = osaVar;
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
        osa osaVar = this.d;
        if (i < osaVar.a.size() || (!osaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        osa osaVar = this.d;
        if (i < osaVar.a.size()) {
            return (Map.Entry) osaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = osa.f;
            osa osaVar = this.d;
            osaVar.c();
            if (this.a < osaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                osaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        rmb.g("remove() was called before next()");
    }
}
