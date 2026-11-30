package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class lra implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final jra d;

    public lra(jra jraVar) {
        this.d = jraVar;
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
        jra jraVar = this.d;
        if (i < jraVar.a.size() || (!jraVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        jra jraVar = this.d;
        if (i < jraVar.a.size()) {
            return (Map.Entry) jraVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = jra.f;
            jra jraVar = this.d;
            jraVar.c();
            if (this.a < jraVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                jraVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        llb.g("remove() was called before next()");
    }
}
