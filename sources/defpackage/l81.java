package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class l81 implements Iterator {
    public final byte a = 5;
    public int b = 0;
    public final int c;
    public final Object d;

    public l81(m4e m4eVar) {
        this.d = m4eVar;
        this.c = m4eVar.size();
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
                    return Byte.valueOf(((o81) obj).m(i2));
                }
                bf5.n();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((m4e) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((gme) obj).g(i4));
                }
                bf5.n();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((v1f) obj).g(i5));
                }
                bf5.n();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((x9f) obj).k(i6));
                }
                bf5.n();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((a5g) obj).g(i7));
                }
                bf5.n();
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

    public l81(gme gmeVar) {
        this.d = gmeVar;
        this.c = gmeVar.h();
    }

    public l81(v1f v1fVar) {
        this.d = v1fVar;
        this.c = v1fVar.k();
    }

    public l81(a5g a5gVar) {
        this.d = a5gVar;
        this.c = a5gVar.h();
    }

    public l81(x9f x9fVar) {
        this.d = x9fVar;
        this.c = x9fVar.g();
    }

    public l81(o81 o81Var) {
        this.d = o81Var;
        this.c = o81Var.size();
    }
}
