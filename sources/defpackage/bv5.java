package defpackage;
public final class bv5 extends wu5 {
    @Override
    public final xu5 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        oth.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final oh9 g() {
        this.c = true;
        return dv5.o(this.b, this.a);
    }
}
