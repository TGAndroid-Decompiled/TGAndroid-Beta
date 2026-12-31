package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class vqa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final tqa d;

    public vqa(tqa tqaVar) {
        this.d = tqaVar;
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
        tqa tqaVar = this.d;
        if (i < tqaVar.a.size() || (!tqaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        tqa tqaVar = this.d;
        if (i < tqaVar.a.size()) {
            return (Map.Entry) tqaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = tqa.f;
            tqa tqaVar = this.d;
            tqaVar.c();
            if (this.a < tqaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                tqaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        une.b("remove() was called before next()");
    }
}
