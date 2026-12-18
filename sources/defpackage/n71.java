package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class n71 implements Iterator {
    public final byte a = 2;
    public int b = 0;
    public final int c;
    public final Object d;

    public n71(g3e g3eVar) {
        this.d = g3eVar;
        this.c = g3eVar.size();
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
                    return Byte.valueOf(((q71) obj).m(i2));
                }
                wd5.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((g3e) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((ale) obj).g(i4));
                }
                wd5.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((q0f) obj).g(i5));
                }
                wd5.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((t8f) obj).k(i6));
                }
                wd5.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((x3g) obj).g(i7));
                }
                wd5.o();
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

    public n71(ale aleVar) {
        this.d = aleVar;
        this.c = aleVar.j();
    }

    public n71(q0f q0fVar) {
        this.d = q0fVar;
        this.c = q0fVar.k();
    }

    public n71(x3g x3gVar) {
        this.d = x3gVar;
        this.c = x3gVar.j();
    }

    public n71(t8f t8fVar) {
        this.d = t8fVar;
        this.c = t8fVar.g();
    }

    public n71(q71 q71Var) {
        this.d = q71Var;
        this.c = q71Var.size();
    }
}
