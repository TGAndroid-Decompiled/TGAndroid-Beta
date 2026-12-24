package defpackage;

import java.util.Iterator;
public final class f3a extends g3a implements Iterator {
    public e3a a;
    public boolean b = true;
    public final h3a c;

    public f3a(h3a h3aVar) {
        this.c = h3aVar;
    }

    @Override
    public final void a(e3a e3aVar) {
        boolean z;
        e3a e3aVar2 = this.a;
        if (e3aVar == e3aVar2) {
            e3a e3aVar3 = e3aVar2.d;
            this.a = e3aVar3;
            if (e3aVar3 == null) {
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
        e3a e3aVar = this.a;
        if (e3aVar != null && e3aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        e3a e3aVar;
        if (this.b) {
            this.b = false;
            e3a e3aVar2 = this.c.a;
            this.a = e3aVar2;
            return e3aVar2;
        }
        e3a e3aVar3 = this.a;
        if (e3aVar3 != null) {
            e3aVar = e3aVar3.c;
        } else {
            e3aVar = null;
        }
        this.a = e3aVar;
        return e3aVar;
    }
}
