package defpackage;

import java.util.Iterator;
public final class et implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public et(ht htVar, byte b) {
        this(htVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = htVar;
                this(htVar.c);
                return;
            default:
                this.e = htVar;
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
                    f = ((ht) obj).f(i);
                    break;
                case 1:
                    f = ((ht) obj).i(i);
                    break;
                default:
                    f = ((kt) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        ka5.n();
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
                    ((ht) obj).g(i);
                    break;
                case 1:
                    ((ht) obj).g(i);
                    break;
                default:
                    ((kt) obj).h(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        fpb.c("Call next() before removing an element.");
    }

    public et(kt ktVar) {
        this(ktVar.c);
        this.d = (byte) 2;
        this.e = ktVar;
    }

    public et(int i) {
        this.a = i;
    }
}
