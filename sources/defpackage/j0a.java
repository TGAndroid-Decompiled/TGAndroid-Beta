package defpackage;

import java.util.Iterator;
public final class j0a extends k0a implements Iterator {
    public i0a a;
    public boolean b = true;
    public final l0a c;

    public j0a(l0a l0aVar) {
        this.c = l0aVar;
    }

    @Override
    public final void a(i0a i0aVar) {
        boolean z;
        i0a i0aVar2 = this.a;
        if (i0aVar == i0aVar2) {
            i0a i0aVar3 = i0aVar2.d;
            this.a = i0aVar3;
            if (i0aVar3 == null) {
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
        i0a i0aVar = this.a;
        if (i0aVar != null && i0aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        i0a i0aVar;
        if (this.b) {
            this.b = false;
            i0a i0aVar2 = this.c.a;
            this.a = i0aVar2;
            return i0aVar2;
        }
        i0a i0aVar3 = this.a;
        if (i0aVar3 != null) {
            i0aVar = i0aVar3.c;
        } else {
            i0aVar = null;
        }
        this.a = i0aVar;
        return i0aVar;
    }
}
