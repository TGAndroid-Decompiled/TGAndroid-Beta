package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class cxa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final axa d;

    public cxa(axa axaVar) {
        this.d = axaVar;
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
        axa axaVar = this.d;
        if (i < axaVar.a.size() || (!axaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        axa axaVar = this.d;
        if (i < axaVar.a.size()) {
            return (Map.Entry) axaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = axa.f;
            axa axaVar = this.d;
            axaVar.c();
            if (this.a < axaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                axaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        irb.b("remove() was called before next()");
    }
}
