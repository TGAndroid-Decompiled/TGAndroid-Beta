package defpackage;

import java.util.Iterator;
public final class g76 extends jee {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public g76(sta staVar) {
        this();
        this.d = (byte) 1;
        this.f = staVar;
        this.e = staVar.c.iterator();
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
        i4h.q(z);
        int F = g19.F(this.b);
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
                        if (((n09) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((sta) obj2).d.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((t5b) ((sta) obj2).d).d.equals(next)) {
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
        ye5.p();
        return null;
    }

    public g76(Iterator it, n09 n09Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = n09Var;
    }

    public g76() {
        super((byte) 0);
        this.b = 2;
    }

    public g76(sta staVar, byte b) {
        this();
        this.d = (byte) 2;
        this.f = staVar;
        this.e = staVar.c.iterator();
    }
}
