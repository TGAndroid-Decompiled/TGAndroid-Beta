package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
public abstract class au2 implements Iterator {
    public final byte a = 0;
    public int b;
    public int c;
    public int d;
    public final AbstractMap e;

    public au2(cu2 cu2Var, byte b) {
        int i;
        this.e = cu2Var;
        this.b = cu2Var.f;
        if (cu2Var.isEmpty()) {
            i = -1;
        } else {
            i = 0;
        }
        this.c = i;
        this.d = -1;
    }

    public abstract Object a(int i);

    public abstract Object b(int i);

    @Override
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.c >= 0) {
                    return true;
                }
                return false;
            case 1:
                if (this.c >= 0) {
                    return true;
                }
                return false;
            default:
                if (this.c >= 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Object next() {
        byte b = this.a;
        int i = -1;
        AbstractMap abstractMap = this.e;
        Object obj = null;
        switch (b) {
            case 0:
                cu2 cu2Var = (cu2) abstractMap;
                if (cu2Var.f == this.b) {
                    if (hasNext()) {
                        int i2 = this.c;
                        this.d = i2;
                        obj = a(i2);
                        int i3 = this.c + 1;
                        if (i3 < cu2Var.h) {
                            i = i3;
                        }
                        this.c = i;
                    } else {
                        bf5.n();
                    }
                } else {
                    wh.b();
                }
                return obj;
            case 1:
                cu2 cu2Var2 = (cu2) abstractMap;
                if (cu2Var2.f == this.b) {
                    if (hasNext()) {
                        int i4 = this.c;
                        this.d = i4;
                        obj = b(i4);
                        int i5 = this.c + 1;
                        if (i5 < cu2Var2.h) {
                            i = i5;
                        }
                        this.c = i;
                    } else {
                        bf5.n();
                    }
                } else {
                    wh.b();
                }
                return obj;
            default:
                cu2 cu2Var3 = (cu2) abstractMap;
                if (cu2Var3.f == this.b) {
                    if (hasNext()) {
                        int i6 = this.c;
                        this.d = i6;
                        obj = b(i6);
                        int i7 = this.c + 1;
                        if (i7 < cu2Var3.h) {
                            i = i7;
                        }
                        this.c = i;
                    } else {
                        bf5.n();
                    }
                } else {
                    wh.b();
                }
                return obj;
        }
    }

    @Override
    public final void remove() {
        byte b = this.a;
        boolean z = false;
        AbstractMap abstractMap = this.e;
        switch (b) {
            case 0:
                cu2 cu2Var = (cu2) abstractMap;
                if (cu2Var.f == this.b) {
                    if (this.d >= 0) {
                        z = true;
                    }
                    tjf.p("no calls to next() since the last call to remove()", z);
                    this.b += 32;
                    int i = this.d;
                    Object obj = cu2.w;
                    cu2Var.remove(cu2Var.g(i));
                    this.c--;
                    this.d = -1;
                    return;
                }
                wh.b();
                return;
            case 1:
                cu2 cu2Var2 = (cu2) abstractMap;
                int i2 = cu2Var2.f;
                int i3 = this.b;
                if (i2 == i3) {
                    int i4 = this.d;
                    if (i4 >= 0) {
                        z = true;
                    }
                    if (z) {
                        this.b = i3 + 32;
                        Object[] objArr = cu2Var2.d;
                        objArr.getClass();
                        cu2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        return;
                    }
                    qac.g("no calls to next() since the last call to remove()");
                    return;
                }
                wh.b();
                return;
            default:
                cu2 cu2Var3 = (cu2) abstractMap;
                int i5 = cu2Var3.f;
                int i6 = this.b;
                if (i5 == i6) {
                    int i7 = this.d;
                    if (i7 >= 0) {
                        z = true;
                    }
                    if (z) {
                        this.b = i6 + 32;
                        Object[] objArr2 = cu2Var3.d;
                        objArr2.getClass();
                        cu2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        return;
                    }
                    qac.g("no calls to next() since the last call to remove()");
                    return;
                }
                wh.b();
                return;
        }
    }

    public au2(cu2 cu2Var, char c) {
        this.e = cu2Var;
        this.b = cu2Var.f;
        this.c = cu2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public au2(cu2 cu2Var) {
        this.e = cu2Var;
        this.b = cu2Var.f;
        this.c = cu2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
