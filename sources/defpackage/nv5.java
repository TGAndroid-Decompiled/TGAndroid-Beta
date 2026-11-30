package defpackage;

import java.util.Iterator;
public final class nv5 extends mcc {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public nv5(pda pdaVar) {
        this();
        this.d = (byte) 1;
        this.f = pdaVar;
        this.e = pdaVar.a.iterator();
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
        yye.p(z);
        int F = km8.F(this.b);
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
                        if (((rl8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((pda) obj2).b.contains(next)) {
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
        kr5.n();
        return null;
    }

    public nv5(Iterator it, rl8 rl8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = rl8Var;
    }

    public nv5() {
        super((byte) 0);
        this.b = 2;
    }
}
