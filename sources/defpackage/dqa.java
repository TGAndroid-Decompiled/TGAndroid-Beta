package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class dqa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final bqa d;

    public dqa(bqa bqaVar) {
        this.d = bqaVar;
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
        bqa bqaVar = this.d;
        if (i < bqaVar.a.size() || (!bqaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        bqa bqaVar = this.d;
        if (i < bqaVar.a.size()) {
            return (Map.Entry) bqaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = bqa.f;
            bqa bqaVar = this.d;
            bqaVar.c();
            if (this.a < bqaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                bqaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        wtb.i("remove() was called before next()");
    }
}
