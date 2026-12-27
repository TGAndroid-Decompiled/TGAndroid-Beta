package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class h81 implements Iterator {
    public final byte a = 1;
    public int b = 0;
    public final int c;
    public final Object d;

    public h81(cpf cpfVar) {
        this.d = cpfVar;
        this.c = cpfVar.size();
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
                    return Byte.valueOf(((k81) obj).m(i2));
                }
                ye5.p();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((cpf) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((v6g) obj).g(i4));
                }
                ye5.p();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((kmg) obj).g(i5));
                }
                ye5.p();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((mug) obj).k(i6));
                }
                ye5.p();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((pph) obj).g(i7));
                }
                ye5.p();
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

    public h81(v6g v6gVar) {
        this.d = v6gVar;
        this.c = v6gVar.h();
    }

    public h81(kmg kmgVar) {
        this.d = kmgVar;
        this.c = kmgVar.k();
    }

    public h81(pph pphVar) {
        this.d = pphVar;
        this.c = pphVar.h();
    }

    public h81(mug mugVar) {
        this.d = mugVar;
        this.c = mugVar.g();
    }

    public h81(k81 k81Var) {
        this.d = k81Var;
        this.c = k81Var.size();
    }
}
