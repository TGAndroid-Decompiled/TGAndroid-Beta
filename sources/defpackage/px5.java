package defpackage;

import java.util.Iterator;
public final class px5 extends yec {
    public int b;
    public Object c;
    public final byte d;
    public final Iterator e;
    public final Object f;

    public px5(zfa zfaVar) {
        this();
        this.d = (byte) 1;
        this.f = zfaVar;
        this.e = zfaVar.a.iterator();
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
        x1f.p(z);
        int F = yo8.F(this.b);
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
                        if (((fo8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((zfa) obj2).b.contains(next)) {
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
        b95.m();
        return null;
    }

    public px5(Iterator it, fo8 fo8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = fo8Var;
    }

    public px5() {
        super((byte) 0);
        this.b = 2;
    }
}
