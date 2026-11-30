package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class l51 implements Iterator {
    public final byte a = 3;
    public int b = 0;
    public final int c;
    public final Object d;

    public l51(skd skdVar) {
        this.d = skdVar;
        this.c = skdVar.size();
    }

    @Override
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 1:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 2:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 3:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 4:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            default:
                if (this.b < this.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Object next() {
        byte b = this.a;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                int i2 = this.b;
                if (i2 < i) {
                    this.b = i2 + 1;
                    return Byte.valueOf(((o51) obj).m(i2));
                }
                kr5.n();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((skd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((m2e) obj).i(i4));
                }
                kr5.n();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((die) obj).i(i5));
                }
                kr5.n();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((gqe) obj).k(i6));
                }
                kr5.n();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((klf) obj).i(i7));
                }
                kr5.n();
                return null;
        }
    }

    @Override
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public l51(m2e m2eVar) {
        this.d = m2eVar;
        this.c = m2eVar.j();
    }

    public l51(die dieVar) {
        this.d = dieVar;
        this.c = dieVar.k();
    }

    public l51(klf klfVar) {
        this.d = klfVar;
        this.c = klfVar.j();
    }

    public l51(gqe gqeVar) {
        this.d = gqeVar;
        this.c = gqeVar.i();
    }

    public l51(o51 o51Var) {
        this.d = o51Var;
        this.c = o51Var.size();
    }
}
