package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class hza implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final fza d;

    public hza(fza fzaVar) {
        this.d = fzaVar;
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
        fza fzaVar = this.d;
        if (i < fzaVar.a.size() || (!fzaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        fza fzaVar = this.d;
        if (i < fzaVar.a.size()) {
            return (Map.Entry) fzaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = fza.f;
            fza fzaVar = this.d;
            fzaVar.c();
            if (this.a < fzaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                fzaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        cub.b("remove() was called before next()");
    }
}
