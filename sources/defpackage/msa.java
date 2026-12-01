package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class msa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final ksa d;

    public msa(ksa ksaVar) {
        this.d = ksaVar;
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
        ksa ksaVar = this.d;
        if (i < ksaVar.a.size() || (!ksaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        ksa ksaVar = this.d;
        if (i < ksaVar.a.size()) {
            return (Map.Entry) ksaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = ksa.f;
            ksa ksaVar = this.d;
            ksaVar.c();
            if (this.a < ksaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                ksaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        nmb.g("remove() was called before next()");
    }
}
