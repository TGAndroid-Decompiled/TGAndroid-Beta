package defpackage;

import java.util.Iterator;
public final class ox5 extends afc {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public ox5(aga agaVar) {
        this();
        this.d = (byte) 1;
        this.f = agaVar;
        this.e = agaVar.a.iterator();
    }

    @Override
    public final boolean hasNext() {
        boolean z;
        Object next;
        if (this.b != 4) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        int F = zo8.F(this.b);
        if (F == 0) {
            return true;
        }
        if (F != 2) {
            this.b = 4;
            byte b = this.d;
            Object obj = null;
            Object obj2 = this.f;
            Iterator it = this.e;
            switch (b) {
                case 0:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((go8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((aga) obj2).b.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
            }
            this.c = obj;
            if (this.b != 3) {
                this.b = 1;
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object next() {
        if (hasNext()) {
            this.b = 2;
            Object obj = this.c;
            this.c = null;
            return obj;
        }
        a95.m();
        return null;
    }

    public ox5(Iterator it, go8 go8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = go8Var;
    }

    public ox5() {
        super((byte) 0);
        this.b = 2;
    }
}
