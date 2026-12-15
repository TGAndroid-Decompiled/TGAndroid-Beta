package defpackage;

import java.util.Iterator;
public final class m1a extends n1a implements Iterator {
    public l1a a;
    public boolean b = true;
    public final o1a c;

    public m1a(o1a o1aVar) {
        this.c = o1aVar;
    }

    @Override
    public final void a(l1a l1aVar) {
        boolean z;
        l1a l1aVar2 = this.a;
        if (l1aVar == l1aVar2) {
            l1a l1aVar3 = l1aVar2.d;
            this.a = l1aVar3;
            if (l1aVar3 == null) {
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
        l1a l1aVar = this.a;
        if (l1aVar != null && l1aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        l1a l1aVar;
        if (this.b) {
            this.b = false;
            l1a l1aVar2 = this.c.a;
            this.a = l1aVar2;
            return l1aVar2;
        }
        l1a l1aVar3 = this.a;
        if (l1aVar3 != null) {
            l1aVar = l1aVar3.c;
        } else {
            l1aVar = null;
        }
        this.a = l1aVar;
        return l1aVar;
    }
}
