package defpackage;

import java.util.Iterator;
public final class d3a extends g3a implements Iterator {
    public e3a a;
    public e3a b;
    public final byte c;

    public d3a(e3a e3aVar, e3a e3aVar2, byte b) {
        this.c = b;
        this.a = e3aVar2;
        this.b = e3aVar;
    }

    @Override
    public final void a(e3a e3aVar) {
        e3a e3aVar2;
        e3a e3aVar3 = this.a;
        e3a e3aVar4 = null;
        if (e3aVar3 == e3aVar && e3aVar == this.b) {
            this.b = null;
            this.a = null;
            e3aVar3 = null;
        }
        e3a e3aVar5 = e3aVar3;
        if (e3aVar3 == e3aVar) {
            switch (this.c) {
                case 0:
                    e3aVar2 = e3aVar3.d;
                    break;
                default:
                    e3aVar2 = e3aVar3.c;
                    break;
            }
            e3aVar5 = e3aVar2;
            this.a = e3aVar5;
        }
        e3a e3aVar6 = this.b;
        if (e3aVar6 == e3aVar) {
            if (e3aVar6 != e3aVar5 && e3aVar5 != null) {
                e3aVar4 = b(e3aVar6);
            }
            this.b = e3aVar4;
        }
    }

    public final e3a b(e3a e3aVar) {
        switch (this.c) {
            case 0:
                return e3aVar.c;
            default:
                return e3aVar.d;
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
        e3a e3aVar;
        e3a e3aVar2 = this.b;
        e3a e3aVar3 = this.a;
        if (e3aVar2 != e3aVar3 && e3aVar3 != null) {
            e3aVar = b(e3aVar2);
        } else {
            e3aVar = null;
        }
        this.b = e3aVar;
        return e3aVar2;
    }
}
