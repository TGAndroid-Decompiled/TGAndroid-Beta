package defpackage;

import java.util.Iterator;
public final class h1a extends k1a implements Iterator {
    public i1a a;
    public i1a b;
    public final byte c;

    public h1a(i1a i1aVar, i1a i1aVar2, byte b) {
        this.c = b;
        this.a = i1aVar2;
        this.b = i1aVar;
    }

    @Override
    public final void a(i1a i1aVar) {
        i1a i1aVar2;
        i1a i1aVar3 = this.a;
        i1a i1aVar4 = null;
        if (i1aVar3 == i1aVar && i1aVar == this.b) {
            this.b = null;
            this.a = null;
            i1aVar3 = null;
        }
        i1a i1aVar5 = i1aVar3;
        if (i1aVar3 == i1aVar) {
            switch (this.c) {
                case 0:
                    i1aVar2 = i1aVar3.d;
                    break;
                default:
                    i1aVar2 = i1aVar3.c;
                    break;
            }
            i1aVar5 = i1aVar2;
            this.a = i1aVar5;
        }
        i1a i1aVar6 = this.b;
        if (i1aVar6 == i1aVar) {
            if (i1aVar6 != i1aVar5 && i1aVar5 != null) {
                i1aVar4 = b(i1aVar6);
            }
            this.b = i1aVar4;
        }
    }

    public final i1a b(i1a i1aVar) {
        switch (this.c) {
            case 0:
                return i1aVar.c;
            default:
                return i1aVar.d;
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
        i1a i1aVar;
        i1a i1aVar2 = this.b;
        i1a i1aVar3 = this.a;
        if (i1aVar2 != i1aVar3 && i1aVar3 != null) {
            i1aVar = b(i1aVar2);
        } else {
            i1aVar = null;
        }
        this.b = i1aVar;
        return i1aVar2;
    }
}
