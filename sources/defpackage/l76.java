package defpackage;

import java.util.Iterator;
public final class l76 extends wtc {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public l76(zsa zsaVar) {
        this();
        this.d = (byte) 1;
        this.f = zsaVar;
        this.e = zsaVar.c.iterator();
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
        tjf.q(z);
        int F = k09.F(this.b);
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
                        if (((rz8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((zsa) obj2).d.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((b5b) ((zsa) obj2).d).d.equals(next)) {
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
        bf5.n();
        return null;
    }

    public l76(Iterator it, rz8 rz8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = rz8Var;
    }

    public l76() {
        super((byte) 0);
        this.b = 2;
    }

    public l76(zsa zsaVar, byte b) {
        this();
        this.d = (byte) 2;
        this.f = zsaVar;
        this.e = zsaVar.c.iterator();
    }
}
