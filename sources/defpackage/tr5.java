package defpackage;
public final class tr5 extends pr5 {
    @Override
    public final qr5 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        q5i.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final wd9 g() {
        this.c = true;
        return vr5.o(this.b, this.a);
    }
}
