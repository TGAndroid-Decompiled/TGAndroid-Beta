package defpackage;

import java.util.Iterator;
public final class ot implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public ot(rt rtVar, byte b) {
        this(rtVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = rtVar;
                this(rtVar.c);
                return;
            default:
                this.e = rtVar;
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
                    f = ((rt) obj).f(i);
                    break;
                case 1:
                    f = ((rt) obj).i(i);
                    break;
                default:
                    f = ((tt) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        wd5.o();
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
                    ((rt) obj).g(i);
                    break;
                case 1:
                    ((rt) obj).g(i);
                    break;
                default:
                    ((tt) obj).f(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        wzb.b("Call next() before removing an element.");
    }

    public ot(tt ttVar) {
        this(ttVar.c);
        this.d = (byte) 2;
        this.e = ttVar;
    }

    public ot(int i) {
        this.a = i;
    }
}
