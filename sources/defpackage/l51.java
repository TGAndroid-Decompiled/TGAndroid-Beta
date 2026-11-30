package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class l51 implements Iterator {
    public final byte a = 5;
    public int b = 0;
    public final int c;
    public final Object d;

    public l51(kmd kmdVar) {
        this.d = kmdVar;
        this.c = kmdVar.size();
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
                d85.m();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((kmd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((f4e) obj).i(i4));
                }
                d85.m();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((wje) obj).i(i5));
                }
                d85.m();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((yre) obj).k(i6));
                }
                d85.m();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((cnf) obj).i(i7));
                }
                d85.m();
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

    public l51(f4e f4eVar) {
        this.d = f4eVar;
        this.c = f4eVar.j();
    }

    public l51(wje wjeVar) {
        this.d = wjeVar;
        this.c = wjeVar.k();
    }

    public l51(cnf cnfVar) {
        this.d = cnfVar;
        this.c = cnfVar.j();
    }

    public l51(yre yreVar) {
        this.d = yreVar;
        this.c = yreVar.i();
    }

    public l51(o51 o51Var) {
        this.d = o51Var;
        this.c = o51Var.size();
    }
}
