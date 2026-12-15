package defpackage;

import java.nio.ByteBuffer;
public abstract class h2 extends z1 {
    public static final xl4 c;
    public static final xl4 d;
    public int a;
    public int b;

    static {
        rb4 rb4Var = new rb4(h2.class, "AbstractFullBox.java");
        c = rb4Var.e(rb4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = rb4Var.e(rb4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = g1f.i(byteBuffer);
        this.b = g1f.a(byteBuffer.get()) + (g1f.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        ds1.s(rb4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        ds1.s(rb4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        h1f.f(this.a, byteBuffer);
        h1f.e(this.b, byteBuffer);
    }
}
