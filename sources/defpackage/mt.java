package defpackage;

import java.util.Iterator;
public final class mt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public mt(pt ptVar, byte b) {
        this(ptVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = ptVar;
                this(ptVar.c);
                return;
            default:
                this.e = ptVar;
                return;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b < this.a) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        Object f;
        if (hasNext()) {
            int i = this.b;
            byte b = this.d;
            Object obj = this.e;
            switch (b) {
                case 0:
                    f = ((pt) obj).f(i);
                    break;
                case 1:
                    f = ((pt) obj).i(i);
                    break;
                default:
                    f = ((rt) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        e95.p();
        return null;
    }

    @Override
    public final void remove() {
        if (this.c) {
            int i = this.b - 1;
            this.b = i;
            byte b = this.d;
            Object obj = this.e;
            switch (b) {
                case 0:
                    ((pt) obj).g(i);
                    break;
                case 1:
                    ((pt) obj).g(i);
                    break;
                default:
                    ((rt) obj).h(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        irb.b("Call next() before removing an element.");
    }

    public mt(rt rtVar) {
        this(rtVar.c);
        this.d = (byte) 2;
        this.e = rtVar;
    }

    public mt(int i) {
        this.a = i;
    }
}
