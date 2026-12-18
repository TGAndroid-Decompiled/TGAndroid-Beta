package defpackage;
public final class sz5 extends nz5 {
    @Override
    public final oz5 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        ygf.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final hp9 g() {
        this.c = true;
        return uz5.o(this.b, this.a);
    }
}
