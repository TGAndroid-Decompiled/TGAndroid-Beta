package defpackage;

import java.util.Iterator;
public final class mv9 implements Iterator {
    public byte a;
    public Object b;
    public int c;
    public int d;
    public final nv9 e;

    public mv9(nv9 nv9Var) {
        this.e = nv9Var;
        this.c = nv9Var.d;
        this.d = nv9Var.c;
    }

    public final boolean a() {
        this.a = (byte) 3;
        int i = this.c;
        if (i == 0) {
            this.a = (byte) 2;
            return false;
        }
        nv9 nv9Var = this.e;
        Object[] objArr = nv9Var.a;
        int i2 = this.d;
        this.b = objArr[i2];
        this.a = (byte) 1;
        this.d = (i2 + 1) % nv9Var.b;
        this.c = i - 1;
        return true;
    }

    @Override
    public final boolean hasNext() {
        byte b = this.a;
        if (b != 0) {
            if (b == 1) {
                return true;
            }
            if (b == 2) {
                return false;
            }
            ei6.j("hasNext called when the iterator is in the FAILED state.");
            return false;
        }
        return a();
    }

    @Override
    public final Object next() {
        byte b = this.a;
        if (b == 1) {
            this.a = (byte) 0;
            return this.b;
        } else if (b != 2 && a()) {
            this.a = (byte) 0;
            return this.b;
        } else {
            e95.p();
            return null;
        }
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
