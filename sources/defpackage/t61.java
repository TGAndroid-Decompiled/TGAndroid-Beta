package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class t61 implements Iterator {
    public final byte a = 2;
    public int b = 0;
    public final int c;
    public final Object d;

    public t61(jwd jwdVar) {
        this.d = jwdVar;
        this.c = jwdVar.size();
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
                    return Byte.valueOf(((w61) obj).m(i2));
                }
                ad5.n();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((jwd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((cee) obj).i(i4));
                }
                ad5.n();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((ste) obj).i(i5));
                }
                ad5.n();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((u1f) obj).k(i6));
                }
                ad5.n();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((zwf) obj).i(i7));
                }
                ad5.n();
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

    public t61(cee ceeVar) {
        this.d = ceeVar;
        this.c = ceeVar.j();
    }

    public t61(ste steVar) {
        this.d = steVar;
        this.c = steVar.k();
    }

    public t61(zwf zwfVar) {
        this.d = zwfVar;
        this.c = zwfVar.j();
    }

    public t61(u1f u1fVar) {
        this.d = u1fVar;
        this.c = u1fVar.i();
    }

    public t61(w61 w61Var) {
        this.d = w61Var;
        this.c = w61Var.size();
    }
}
