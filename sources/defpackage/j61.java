package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class j61 implements Iterator {
    public final byte a = 5;
    public int b = 0;
    public final int c;
    public final Object d;

    public j61(ood oodVar) {
        this.d = oodVar;
        this.c = oodVar.size();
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
                    return Byte.valueOf(((m61) obj).m(i2));
                }
                w95.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((ood) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((h6e) obj).i(i4));
                }
                w95.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((xle) obj).i(i5));
                }
                w95.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((zte) obj).k(i6));
                }
                w95.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((epf) obj).i(i7));
                }
                w95.o();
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

    public j61(h6e h6eVar) {
        this.d = h6eVar;
        this.c = h6eVar.j();
    }

    public j61(xle xleVar) {
        this.d = xleVar;
        this.c = xleVar.k();
    }

    public j61(epf epfVar) {
        this.d = epfVar;
        this.c = epfVar.j();
    }

    public j61(zte zteVar) {
        this.d = zteVar;
        this.c = zteVar.i();
    }

    public j61(m61 m61Var) {
        this.d = m61Var;
        this.c = m61Var.size();
    }
}
