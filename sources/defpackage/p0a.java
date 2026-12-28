package defpackage;

import java.util.Iterator;
public final class p0a extends q0a implements Iterator {
    public o0a a;
    public boolean b = true;
    public final r0a c;

    public p0a(r0a r0aVar) {
        this.c = r0aVar;
    }

    @Override
    public final void a(o0a o0aVar) {
        boolean z;
        o0a o0aVar2 = this.a;
        if (o0aVar == o0aVar2) {
            o0a o0aVar3 = o0aVar2.d;
            this.a = o0aVar3;
            if (o0aVar3 == null) {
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
        o0a o0aVar = this.a;
        if (o0aVar != null && o0aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        o0a o0aVar;
        if (this.b) {
            this.b = false;
            o0a o0aVar2 = this.c.a;
            this.a = o0aVar2;
            return o0aVar2;
        }
        o0a o0aVar3 = this.a;
        if (o0aVar3 != null) {
            o0aVar = o0aVar3.c;
        } else {
            o0aVar = null;
        }
        this.a = o0aVar;
        return o0aVar;
    }
}
