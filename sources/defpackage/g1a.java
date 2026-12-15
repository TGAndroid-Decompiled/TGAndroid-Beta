package defpackage;

import java.util.Iterator;
public final class g1a extends h1a implements Iterator {
    public f1a a;
    public boolean b = true;
    public final i1a c;

    public g1a(i1a i1aVar) {
        this.c = i1aVar;
    }

    @Override
    public final void a(f1a f1aVar) {
        boolean z;
        f1a f1aVar2 = this.a;
        if (f1aVar == f1aVar2) {
            f1a f1aVar3 = f1aVar2.d;
            this.a = f1aVar3;
            if (f1aVar3 == null) {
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
        f1a f1aVar = this.a;
        if (f1aVar != null && f1aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        f1a f1aVar;
        if (this.b) {
            this.b = false;
            f1a f1aVar2 = this.c.a;
            this.a = f1aVar2;
            return f1aVar2;
        }
        f1a f1aVar3 = this.a;
        if (f1aVar3 != null) {
            f1aVar = f1aVar3.c;
        } else {
            f1aVar = null;
        }
        this.a = f1aVar;
        return f1aVar;
    }
}
