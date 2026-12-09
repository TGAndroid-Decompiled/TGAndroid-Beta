package defpackage;

import java.nio.ByteBuffer;
public abstract class h2 extends z1 {
    public static final so4 c;
    public static final so4 d;
    public int a;
    public int b;

    static {
        cb4 cb4Var = new cb4(h2.class, "AbstractFullBox.java");
        c = cb4Var.e(cb4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = cb4Var.e(cb4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
    }

    @Override
    public void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
    }

    public final int d() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.b;
    }

    public final int e() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.a;
    }

    public final void f(ByteBuffer byteBuffer) {
        this.a = lze.i(byteBuffer);
        this.b = lze.a(byteBuffer.get()) + (lze.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        nq1.s(cb4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        nq1.s(cb4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        mze.f(this.a, byteBuffer);
        mze.e(this.b, byteBuffer);
    }
}
