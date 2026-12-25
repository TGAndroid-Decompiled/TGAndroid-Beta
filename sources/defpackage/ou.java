package defpackage;

import java.util.Iterator;
public final class ou implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public ou(ru ruVar, byte b) {
        this(ruVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = ruVar;
                this(ruVar.c);
                return;
            default:
                this.e = ruVar;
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
                    f = ((ru) obj).f(i);
                    break;
                case 1:
                    f = ((ru) obj).i(i);
                    break;
                default:
                    f = ((tu) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        bf5.n();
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
                    ((ru) obj).g(i);
                    break;
                case 1:
                    ((ru) obj).g(i);
                    break;
                default:
                    ((tu) obj).c(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        qac.g("Call next() before removing an element.");
    }

    public ou(tu tuVar) {
        this(tuVar.c);
        this.d = (byte) 2;
        this.e = tuVar;
    }

    public ou(int i) {
        this.a = i;
    }
}
