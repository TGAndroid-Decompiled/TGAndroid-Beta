package defpackage;

import java.util.Iterator;
public final class ey5 extends vgf {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public ey5(hs5 hs5Var, hs5 hs5Var2) {
        this();
        this.d = (byte) 1;
        this.f = hs5Var2;
        this.e = hs5Var.iterator();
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
        a7i.q(z);
        int F = qp8.F(this.b);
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
                        if (((xo8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((hs5) obj2).contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((vpa) obj2).d.equals(next)) {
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
        c85.o();
        return null;
    }

    public ey5(Iterator it, xo8 xo8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = xo8Var;
    }

    public ey5() {
        super((byte) 0);
        this.b = 2;
    }

    public ey5(hs5 hs5Var, vpa vpaVar) {
        this();
        this.d = (byte) 2;
        this.f = vpaVar;
        this.e = hs5Var.iterator();
    }
}
