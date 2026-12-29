package defpackage;

import java.util.Iterator;
public final class i2a extends j2a implements Iterator {
    public h2a a;
    public boolean b = true;
    public final k2a c;

    public i2a(k2a k2aVar) {
        this.c = k2aVar;
    }

    @Override
    public final void a(h2a h2aVar) {
        boolean z;
        h2a h2aVar2 = this.a;
        if (h2aVar == h2aVar2) {
            h2a h2aVar3 = h2aVar2.d;
            this.a = h2aVar3;
            if (h2aVar3 == null) {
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
        h2a h2aVar = this.a;
        if (h2aVar != null && h2aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        h2a h2aVar;
        if (this.b) {
            this.b = false;
            h2a h2aVar2 = this.c.a;
            this.a = h2aVar2;
            return h2aVar2;
        }
        h2a h2aVar3 = this.a;
        if (h2aVar3 != null) {
            h2aVar = h2aVar3.c;
        } else {
            h2aVar = null;
        }
        this.a = h2aVar;
        return h2aVar;
    }
}
