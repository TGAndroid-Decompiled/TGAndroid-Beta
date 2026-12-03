package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ita implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final gta d;

    public ita(gta gtaVar) {
        this.d = gtaVar;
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
        gta gtaVar = this.d;
        if (i < gtaVar.a.size() || (!gtaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        gta gtaVar = this.d;
        if (i < gtaVar.a.size()) {
            return (Map.Entry) gtaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = gta.f;
            gta gtaVar = this.d;
            gtaVar.c();
            if (this.a < gtaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                gtaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        jnb.g("remove() was called before next()");
    }
}
