package defpackage;

import java.util.Iterator;
public final class mu implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public mu(pu puVar, byte b) {
        this(puVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = puVar;
                this(puVar.c);
                return;
            default:
                this.e = puVar;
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
                    f = ((pu) obj).f(i);
                    break;
                case 1:
                    f = ((pu) obj).i(i);
                    break;
                default:
                    f = ((ru) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        ye5.p();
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
                    ((pu) obj).g(i);
                    break;
                case 1:
                    ((pu) obj).g(i);
                    break;
                default:
                    ((ru) obj).c(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        dld.b("Call next() before removing an element.");
    }

    public mu(ru ruVar) {
        this(ruVar.c);
        this.d = (byte) 2;
        this.e = ruVar;
    }

    public mu(int i) {
        this.a = i;
    }
}
