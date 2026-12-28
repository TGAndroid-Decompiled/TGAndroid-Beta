package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class d71 implements Iterator {
    public final byte a = 2;
    public int b = 0;
    public final int c;
    public final Object d;

    public d71(ifg ifgVar) {
        this.d = ifgVar;
        this.c = ifgVar.size();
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
                    return Byte.valueOf(((g71) obj).m(i2));
                }
                ua5.n();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((ifg) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((dxg) obj).g(i4));
                }
                ua5.n();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((rch) obj).g(i5));
                }
                ua5.n();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((tkh) obj).k(i6));
                }
                ua5.n();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((xfi) obj).g(i7));
                }
                ua5.n();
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

    public d71(dxg dxgVar) {
        this.d = dxgVar;
        this.c = dxgVar.h();
    }

    public d71(rch rchVar) {
        this.d = rchVar;
        this.c = rchVar.k();
    }

    public d71(xfi xfiVar) {
        this.d = xfiVar;
        this.c = xfiVar.h();
    }

    public d71(tkh tkhVar) {
        this.d = tkhVar;
        this.c = tkhVar.g();
    }

    public d71(g71 g71Var) {
        this.d = g71Var;
        this.c = g71Var.size();
    }
}
