package defpackage;

import java.util.Iterator;
public final class g66 extends xsc {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public g66(isa isaVar) {
        this();
        this.d = (byte) 1;
        this.f = isaVar;
        this.e = isaVar.c.iterator();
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
        nif.q(z);
        int F = wz8.F(this.b);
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
                        if (((dz8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((isa) obj2).d.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((e4b) ((isa) obj2).d).d.equals(next)) {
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
        wd5.o();
        return null;
    }

    public g66(Iterator it, dz8 dz8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = dz8Var;
    }

    public g66() {
        super((byte) 0);
        this.b = 2;
    }

    public g66(isa isaVar, byte b) {
        this();
        this.d = (byte) 2;
        this.f = isaVar;
        this.e = isaVar.c.iterator();
    }
}
