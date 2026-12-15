package defpackage;

import java.util.Iterator;
public final class k1a extends n1a implements Iterator {
    public l1a a;
    public l1a b;
    public final byte c;

    public k1a(l1a l1aVar, l1a l1aVar2, byte b) {
        this.c = b;
        this.a = l1aVar2;
        this.b = l1aVar;
    }

    @Override
    public final void a(l1a l1aVar) {
        l1a l1aVar2;
        l1a l1aVar3 = this.a;
        l1a l1aVar4 = null;
        if (l1aVar3 == l1aVar && l1aVar == this.b) {
            this.b = null;
            this.a = null;
            l1aVar3 = null;
        }
        l1a l1aVar5 = l1aVar3;
        if (l1aVar3 == l1aVar) {
            switch (this.c) {
                case 0:
                    l1aVar2 = l1aVar3.d;
                    break;
                default:
                    l1aVar2 = l1aVar3.c;
                    break;
            }
            l1aVar5 = l1aVar2;
            this.a = l1aVar5;
        }
        l1a l1aVar6 = this.b;
        if (l1aVar6 == l1aVar) {
            if (l1aVar6 != l1aVar5 && l1aVar5 != null) {
                l1aVar4 = b(l1aVar6);
            }
            this.b = l1aVar4;
        }
    }

    public final l1a b(l1a l1aVar) {
        switch (this.c) {
            case 0:
                return l1aVar.c;
            default:
                return l1aVar.d;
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
        l1a l1aVar;
        l1a l1aVar2 = this.b;
        l1a l1aVar3 = this.a;
        if (l1aVar2 != l1aVar3 && l1aVar3 != null) {
            l1aVar = b(l1aVar2);
        } else {
            l1aVar = null;
        }
        this.b = l1aVar;
        return l1aVar2;
    }
}
