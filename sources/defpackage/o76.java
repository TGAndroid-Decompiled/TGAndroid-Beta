package defpackage;

import java.util.Iterator;
public final class o76 extends fvc {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public o76(zta ztaVar) {
        this();
        this.d = (byte) 1;
        this.f = ztaVar;
        this.e = ztaVar.c.iterator();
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
        alf.q(z);
        int F = j19.F(this.b);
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
                        if (((q09) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((zta) obj2).d.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((a6b) ((zta) obj2).d).d.equals(next)) {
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
        ff5.o();
        return null;
    }

    public o76(Iterator it, q09 q09Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = q09Var;
    }

    public o76() {
        super((byte) 0);
        this.b = 2;
    }

    public o76(zta ztaVar, byte b) {
        this();
        this.d = (byte) 2;
        this.f = ztaVar;
        this.e = ztaVar.c.iterator();
    }
}
