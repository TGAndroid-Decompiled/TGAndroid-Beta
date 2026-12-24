package defpackage;

import java.util.Iterator;
public final class kaa extends naa implements Iterator {
    public laa a;
    public laa b;
    public final byte c;

    public kaa(laa laaVar, laa laaVar2, byte b) {
        this.c = b;
        this.a = laaVar2;
        this.b = laaVar;
    }

    @Override
    public final void a(laa laaVar) {
        laa laaVar2;
        laa laaVar3 = this.a;
        laa laaVar4 = null;
        if (laaVar3 == laaVar && laaVar == this.b) {
            this.b = null;
            this.a = null;
            laaVar3 = null;
        }
        laa laaVar5 = laaVar3;
        if (laaVar3 == laaVar) {
            switch (this.c) {
                case 0:
                    laaVar2 = laaVar3.d;
                    break;
                default:
                    laaVar2 = laaVar3.c;
                    break;
            }
            laaVar5 = laaVar2;
            this.a = laaVar5;
        }
        laa laaVar6 = this.b;
        if (laaVar6 == laaVar) {
            if (laaVar6 != laaVar5 && laaVar5 != null) {
                laaVar4 = b(laaVar6);
            }
            this.b = laaVar4;
        }
    }

    public final laa b(laa laaVar) {
        switch (this.c) {
            case 0:
                return laaVar.c;
            default:
                return laaVar.d;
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
        laa laaVar;
        laa laaVar2 = this.b;
        laa laaVar3 = this.a;
        if (laaVar2 != laaVar3 && laaVar3 != null) {
            laaVar = b(laaVar2);
        } else {
            laaVar = null;
        }
        this.b = laaVar;
        return laaVar2;
    }
}
