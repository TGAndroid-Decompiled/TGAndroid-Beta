package defpackage;

import java.util.Iterator;
public final class k9a extends n9a implements Iterator {
    public l9a a;
    public l9a b;
    public final byte c;

    public k9a(l9a l9aVar, l9a l9aVar2, byte b) {
        this.c = b;
        this.a = l9aVar2;
        this.b = l9aVar;
    }

    @Override
    public final void a(l9a l9aVar) {
        l9a l9aVar2;
        l9a l9aVar3 = this.a;
        l9a l9aVar4 = null;
        if (l9aVar3 == l9aVar && l9aVar == this.b) {
            this.b = null;
            this.a = null;
            l9aVar3 = null;
        }
        l9a l9aVar5 = l9aVar3;
        if (l9aVar3 == l9aVar) {
            switch (this.c) {
                case 0:
                    l9aVar2 = l9aVar3.d;
                    break;
                default:
                    l9aVar2 = l9aVar3.c;
                    break;
            }
            l9aVar5 = l9aVar2;
            this.a = l9aVar5;
        }
        l9a l9aVar6 = this.b;
        if (l9aVar6 == l9aVar) {
            if (l9aVar6 != l9aVar5 && l9aVar5 != null) {
                l9aVar4 = b(l9aVar6);
            }
            this.b = l9aVar4;
        }
    }

    public final l9a b(l9a l9aVar) {
        switch (this.c) {
            case 0:
                return l9aVar.c;
            default:
                return l9aVar.d;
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
        l9a l9aVar;
        l9a l9aVar2 = this.b;
        l9a l9aVar3 = this.a;
        if (l9aVar2 != l9aVar3 && l9aVar3 != null) {
            l9aVar = b(l9aVar2);
        } else {
            l9aVar = null;
        }
        this.b = l9aVar;
        return l9aVar2;
    }
}
