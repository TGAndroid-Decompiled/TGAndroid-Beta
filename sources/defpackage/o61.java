package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class o61 implements Iterator {
    public final byte a = 2;
    public int b = 0;
    public final int c;
    public final Object d;

    public o61(iqd iqdVar) {
        this.d = iqdVar;
        this.c = iqdVar.size();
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
                    return Byte.valueOf(((r61) obj).m(i2));
                }
                ka5.n();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((iqd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((c8e) obj).i(i4));
                }
                ka5.n();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((sne) obj).i(i5));
                }
                ka5.n();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((uve) obj).k(i6));
                }
                ka5.n();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((zqf) obj).i(i7));
                }
                ka5.n();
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

    public o61(c8e c8eVar) {
        this.d = c8eVar;
        this.c = c8eVar.j();
    }

    public o61(sne sneVar) {
        this.d = sneVar;
        this.c = sneVar.k();
    }

    public o61(zqf zqfVar) {
        this.d = zqfVar;
        this.c = zqfVar.j();
    }

    public o61(uve uveVar) {
        this.d = uveVar;
        this.c = uveVar.i();
    }

    public o61(r61 r61Var) {
        this.d = r61Var;
        this.c = r61Var.size();
    }
}
