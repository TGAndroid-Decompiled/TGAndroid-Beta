package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class n81 implements Iterator {
    public final byte a = 3;
    public int b = 0;
    public final int c;
    public final Object d;

    public n81(v5e v5eVar) {
        this.d = v5eVar;
        this.c = v5eVar.size();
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
                    return Byte.valueOf(((q81) obj).m(i2));
                }
                ff5.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((v5e) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((pne) obj).g(i4));
                }
                ff5.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((e3f) obj).g(i5));
                }
                ff5.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((gbf) obj).k(i6));
                }
                ff5.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((j6g) obj).g(i7));
                }
                ff5.o();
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

    public n81(pne pneVar) {
        this.d = pneVar;
        this.c = pneVar.h();
    }

    public n81(e3f e3fVar) {
        this.d = e3fVar;
        this.c = e3fVar.k();
    }

    public n81(j6g j6gVar) {
        this.d = j6gVar;
        this.c = j6gVar.h();
    }

    public n81(gbf gbfVar) {
        this.d = gbfVar;
        this.c = gbfVar.g();
    }

    public n81(q81 q81Var) {
        this.d = q81Var;
        this.c = q81Var.size();
    }
}
