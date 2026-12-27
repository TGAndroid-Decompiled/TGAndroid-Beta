package defpackage;
public final class r06 extends m06 {
    @Override
    public final n06 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        u2h.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final tq9 g() {
        this.c = true;
        return t06.o(this.b, this.a);
    }
}
