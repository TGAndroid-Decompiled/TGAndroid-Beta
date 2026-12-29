package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class e71 implements Iterator {
    public final byte a = 1;
    public int b = 0;
    public final int c;
    public final Object d;

    public e71(cjg cjgVar) {
        this.d = cjgVar;
        this.c = cjgVar.size();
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
                    return Byte.valueOf(((h71) obj).m(i2));
                }
                wa5.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((cjg) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((x0h) obj).g(i4));
                }
                wa5.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((lgh) obj).g(i5));
                }
                wa5.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((noh) obj).k(i6));
                }
                wa5.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((rji) obj).g(i7));
                }
                wa5.o();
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

    public e71(x0h x0hVar) {
        this.d = x0hVar;
        this.c = x0hVar.h();
    }

    public e71(lgh lghVar) {
        this.d = lghVar;
        this.c = lghVar.k();
    }

    public e71(rji rjiVar) {
        this.d = rjiVar;
        this.c = rjiVar.h();
    }

    public e71(noh nohVar) {
        this.d = nohVar;
        this.c = nohVar.g();
    }

    public e71(h71 h71Var) {
        this.d = h71Var;
        this.c = h71Var.size();
    }
}
