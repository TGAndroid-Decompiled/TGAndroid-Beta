package defpackage;
public final class dv5 extends yu5 {
    @Override
    public final zu5 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        fxh.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final gj9 g() {
        this.c = true;
        return fv5.o(this.b, this.a);
    }
}
