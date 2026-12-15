package defpackage;

import java.util.Iterator;
public final class j1a extends k1a implements Iterator {
    public i1a a;
    public boolean b = true;
    public final l1a c;

    public j1a(l1a l1aVar) {
        this.c = l1aVar;
    }

    @Override
    public final void a(i1a i1aVar) {
        boolean z;
        i1a i1aVar2 = this.a;
        if (i1aVar == i1aVar2) {
            i1a i1aVar3 = i1aVar2.d;
            this.a = i1aVar3;
            if (i1aVar3 == null) {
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
        i1a i1aVar = this.a;
        if (i1aVar != null && i1aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        i1a i1aVar;
        if (this.b) {
            this.b = false;
            i1a i1aVar2 = this.c.a;
            this.a = i1aVar2;
            return i1aVar2;
        }
        i1a i1aVar3 = this.a;
        if (i1aVar3 != null) {
            i1aVar = i1aVar3.c;
        } else {
            i1aVar = null;
        }
        this.a = i1aVar;
        return i1aVar;
    }
}
