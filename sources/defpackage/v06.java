package defpackage;
public final class v06 extends q06 {
    @Override
    public final r06 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        fif.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final zp9 g() {
        this.c = true;
        return x06.o(this.b, this.a);
    }
}
