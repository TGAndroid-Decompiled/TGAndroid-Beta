package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class s61 implements Iterator {
    public final byte a = 4;
    public int b = 0;
    public final int c;
    public final Object d;

    public s61(tqg tqgVar) {
        this.d = tqgVar;
        this.c = tqgVar.size();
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
                    return Byte.valueOf(((v61) obj).m(i2));
                }
                c85.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((tqg) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((l8h) obj).g(i4));
                }
                c85.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((znh) obj).g(i5));
                }
                c85.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((bwh) obj).k(i6));
                }
                c85.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((cri) obj).g(i7));
                }
                c85.o();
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

    public s61(l8h l8hVar) {
        this.d = l8hVar;
        this.c = l8hVar.h();
    }

    public s61(znh znhVar) {
        this.d = znhVar;
        this.c = znhVar.k();
    }

    public s61(cri criVar) {
        this.d = criVar;
        this.c = criVar.h();
    }

    public s61(bwh bwhVar) {
        this.d = bwhVar;
        this.c = bwhVar.g();
    }

    public s61(v61 v61Var) {
        this.d = v61Var;
        this.c = v61Var.size();
    }
}
