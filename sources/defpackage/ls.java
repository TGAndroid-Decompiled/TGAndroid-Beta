package defpackage;

import java.util.Iterator;
public final class ls implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public ls(os osVar, byte b) {
        this(osVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = osVar;
                this(osVar.c);
                return;
            default:
                this.e = osVar;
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
                    f = ((os) obj).f(i);
                    break;
                case 1:
                    f = ((os) obj).i(i);
                    break;
                default:
                    f = ((qs) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        b95.m();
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
                    ((os) obj).g(i);
                    break;
                case 1:
                    ((os) obj).g(i);
                    break;
                default:
                    ((qs) obj).h(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        qmb.g("Call next() before removing an element.");
    }

    public ls(qs qsVar) {
        this(qsVar.c);
        this.d = (byte) 2;
        this.e = qsVar;
    }

    public ls(int i) {
        this.a = i;
    }
}
