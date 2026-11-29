package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class mqa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final kqa d;

    public mqa(kqa kqaVar) {
        this.d = kqaVar;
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
        kqa kqaVar = this.d;
        if (i < kqaVar.a.size() || (!kqaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        kqa kqaVar = this.d;
        if (i < kqaVar.a.size()) {
            return (Map.Entry) kqaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = kqa.f;
            kqa kqaVar = this.d;
            kqaVar.c();
            if (this.a < kqaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                kqaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        okb.g("remove() was called before next()");
    }
}
