package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class j61 implements Iterator {
    public final byte a = 1;
    public int b = 0;
    public final int c;
    public final Object d;

    public j61(eqd eqdVar) {
        this.d = eqdVar;
        this.c = eqdVar.size();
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
                ea5.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((eqd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((x7e) obj).i(i4));
                }
                ea5.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((mne) obj).i(i5));
                }
                ea5.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((pve) obj).k(i6));
                }
                ea5.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((tqf) obj).i(i7));
                }
                ea5.o();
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

    public j61(x7e x7eVar) {
        this.d = x7eVar;
        this.c = x7eVar.j();
    }

    public j61(mne mneVar) {
        this.d = mneVar;
        this.c = mneVar.k();
    }

    public j61(tqf tqfVar) {
        this.d = tqfVar;
        this.c = tqfVar.j();
    }

    public j61(pve pveVar) {
        this.d = pveVar;
        this.c = pveVar.i();
    }

    public j61(m61 m61Var) {
        this.d = m61Var;
        this.c = m61Var.size();
    }
}
