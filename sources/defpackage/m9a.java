package defpackage;

import java.util.Iterator;
public final class m9a extends n9a implements Iterator {
    public l9a a;
    public boolean b = true;
    public final o9a c;

    public m9a(o9a o9aVar) {
        this.c = o9aVar;
    }

    @Override
    public final void a(l9a l9aVar) {
        boolean z;
        l9a l9aVar2 = this.a;
        if (l9aVar == l9aVar2) {
            l9a l9aVar3 = l9aVar2.d;
            this.a = l9aVar3;
            if (l9aVar3 == null) {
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
        l9a l9aVar = this.a;
        if (l9aVar != null && l9aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        l9a l9aVar;
        if (this.b) {
            this.b = false;
            l9a l9aVar2 = this.c.a;
            this.a = l9aVar2;
            return l9aVar2;
        }
        l9a l9aVar3 = this.a;
        if (l9aVar3 != null) {
            l9aVar = l9aVar3.c;
        } else {
            l9aVar = null;
        }
        this.a = l9aVar;
        return l9aVar;
    }
}
