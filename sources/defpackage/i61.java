package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class i61 implements Iterator {
    public final byte a = 4;
    public int b = 0;
    public final int c;
    public final Object d;

    public i61(pod podVar) {
        this.d = podVar;
        this.c = podVar.size();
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
                    return Byte.valueOf(((l61) obj).m(i2));
                }
                v95.m();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((pod) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((i6e) obj).i(i4));
                }
                v95.m();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((yle) obj).i(i5));
                }
                v95.m();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((aue) obj).k(i6));
                }
                v95.m();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((fpf) obj).i(i7));
                }
                v95.m();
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

    public i61(i6e i6eVar) {
        this.d = i6eVar;
        this.c = i6eVar.j();
    }

    public i61(yle yleVar) {
        this.d = yleVar;
        this.c = yleVar.k();
    }

    public i61(fpf fpfVar) {
        this.d = fpfVar;
        this.c = fpfVar.j();
    }

    public i61(aue aueVar) {
        this.d = aueVar;
        this.c = aueVar.i();
    }

    public i61(l61 l61Var) {
        this.d = l61Var;
        this.c = l61Var.size();
    }
}
