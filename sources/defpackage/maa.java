package defpackage;

import java.util.Iterator;
public final class maa extends naa implements Iterator {
    public laa a;
    public boolean b = true;
    public final oaa c;

    public maa(oaa oaaVar) {
        this.c = oaaVar;
    }

    @Override
    public final void a(laa laaVar) {
        boolean z;
        laa laaVar2 = this.a;
        if (laaVar == laaVar2) {
            laa laaVar3 = laaVar2.d;
            this.a = laaVar3;
            if (laaVar3 == null) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b) {
            if (this.c.a != null) {
                return true;
            }
            return false;
        }
        laa laaVar = this.a;
        if (laaVar != null && laaVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        laa laaVar;
        if (this.b) {
            this.b = false;
            laa laaVar2 = this.c.a;
            this.a = laaVar2;
            return laaVar2;
        }
        laa laaVar3 = this.a;
        if (laaVar3 != null) {
            laaVar = laaVar3.c;
        } else {
            laaVar = null;
        }
        this.a = laaVar;
        return laaVar;
    }
}
