package defpackage;

import java.util.Iterator;
public final class lt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public lt(ot otVar, byte b) {
        this(otVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = otVar;
                this(otVar.c);
                return;
            default:
                this.e = otVar;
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
                    f = ((ot) obj).f(i);
                    break;
                case 1:
                    f = ((ot) obj).i(i);
                    break;
                default:
                    f = ((qt) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        pb5.o();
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
                    ((ot) obj).g(i);
                    break;
                case 1:
                    ((ot) obj).g(i);
                    break;
                default:
                    ((qt) obj).h(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        bqb.d("Call next() before removing an element.");
    }

    public lt(qt qtVar) {
        this(qtVar.c);
        this.d = (byte) 2;
        this.e = qtVar;
    }

    public lt(int i) {
        this.a = i;
    }
}
