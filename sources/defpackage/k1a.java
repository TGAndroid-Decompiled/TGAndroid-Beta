package defpackage;

import java.util.Iterator;
public final class k1a extends l1a implements Iterator {
    public j1a a;
    public boolean b = true;
    public final m1a c;

    public k1a(m1a m1aVar) {
        this.c = m1aVar;
    }

    @Override
    public final void a(j1a j1aVar) {
        boolean z;
        j1a j1aVar2 = this.a;
        if (j1aVar == j1aVar2) {
            j1a j1aVar3 = j1aVar2.d;
            this.a = j1aVar3;
            if (j1aVar3 == null) {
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
        j1a j1aVar = this.a;
        if (j1aVar != null && j1aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        j1a j1aVar;
        if (this.b) {
            this.b = false;
            j1a j1aVar2 = this.c.a;
            this.a = j1aVar2;
            return j1aVar2;
        }
        j1a j1aVar3 = this.a;
        if (j1aVar3 != null) {
            j1aVar = j1aVar3.c;
        } else {
            j1aVar = null;
        }
        this.a = j1aVar;
        return j1aVar;
    }
}
