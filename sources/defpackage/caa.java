package defpackage;

import java.util.Iterator;
public final class caa extends faa implements Iterator {
    public daa a;
    public daa b;
    public final byte c;

    public caa(daa daaVar, daa daaVar2, byte b) {
        this.c = b;
        this.a = daaVar2;
        this.b = daaVar;
    }

    @Override
    public final void a(daa daaVar) {
        daa daaVar2;
        daa daaVar3 = this.a;
        daa daaVar4 = null;
        if (daaVar3 == daaVar && daaVar == this.b) {
            this.b = null;
            this.a = null;
            daaVar3 = null;
        }
        daa daaVar5 = daaVar3;
        if (daaVar3 == daaVar) {
            switch (this.c) {
                case 0:
                    daaVar2 = daaVar3.d;
                    break;
                default:
                    daaVar2 = daaVar3.c;
                    break;
            }
            daaVar5 = daaVar2;
            this.a = daaVar5;
        }
        daa daaVar6 = this.b;
        if (daaVar6 == daaVar) {
            if (daaVar6 != daaVar5 && daaVar5 != null) {
                daaVar4 = b(daaVar6);
            }
            this.b = daaVar4;
        }
    }

    public final daa b(daa daaVar) {
        switch (this.c) {
            case 0:
                return daaVar.c;
            default:
                return daaVar.d;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        daa daaVar;
        daa daaVar2 = this.b;
        daa daaVar3 = this.a;
        if (daaVar2 != daaVar3 && daaVar3 != null) {
            daaVar = b(daaVar2);
        } else {
            daaVar = null;
        }
        this.b = daaVar;
        return daaVar2;
    }
}
