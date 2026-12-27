package defpackage;

import java.util.Iterator;
public final class eaa extends faa implements Iterator {
    public daa a;
    public boolean b = true;
    public final gaa c;

    public eaa(gaa gaaVar) {
        this.c = gaaVar;
    }

    @Override
    public final void a(daa daaVar) {
        boolean z;
        daa daaVar2 = this.a;
        if (daaVar == daaVar2) {
            daa daaVar3 = daaVar2.d;
            this.a = daaVar3;
            if (daaVar3 == null) {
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
        daa daaVar = this.a;
        if (daaVar != null && daaVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        daa daaVar;
        if (this.b) {
            this.b = false;
            daa daaVar2 = this.c.a;
            this.a = daaVar2;
            return daaVar2;
        }
        daa daaVar3 = this.a;
        if (daaVar3 != null) {
            daaVar = daaVar3.c;
        } else {
            daaVar = null;
        }
        this.a = daaVar;
        return daaVar;
    }
}
