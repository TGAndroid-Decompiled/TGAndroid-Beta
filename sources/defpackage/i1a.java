package defpackage;

import java.util.Iterator;
public final class i1a extends l1a implements Iterator {
    public j1a a;
    public j1a b;
    public final byte c;

    public i1a(j1a j1aVar, j1a j1aVar2, byte b) {
        this.c = b;
        this.a = j1aVar2;
        this.b = j1aVar;
    }

    @Override
    public final void a(j1a j1aVar) {
        j1a j1aVar2;
        j1a j1aVar3 = this.a;
        j1a j1aVar4 = null;
        if (j1aVar3 == j1aVar && j1aVar == this.b) {
            this.b = null;
            this.a = null;
            j1aVar3 = null;
        }
        j1a j1aVar5 = j1aVar3;
        if (j1aVar3 == j1aVar) {
            switch (this.c) {
                case 0:
                    j1aVar2 = j1aVar3.d;
                    break;
                default:
                    j1aVar2 = j1aVar3.c;
                    break;
            }
            j1aVar5 = j1aVar2;
            this.a = j1aVar5;
        }
        j1a j1aVar6 = this.b;
        if (j1aVar6 == j1aVar) {
            if (j1aVar6 != j1aVar5 && j1aVar5 != null) {
                j1aVar4 = b(j1aVar6);
            }
            this.b = j1aVar4;
        }
    }

    public final j1a b(j1a j1aVar) {
        switch (this.c) {
            case 0:
                return j1aVar.c;
            default:
                return j1aVar.d;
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
        j1a j1aVar;
        j1a j1aVar2 = this.b;
        j1a j1aVar3 = this.a;
        if (j1aVar2 != j1aVar3 && j1aVar3 != null) {
            j1aVar = b(j1aVar2);
        } else {
            j1aVar = null;
        }
        this.b = j1aVar;
        return j1aVar2;
    }
}
