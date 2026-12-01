package defpackage;

import java.nio.ByteBuffer;
public abstract class h2 extends z1 {
    public static final li4 c;
    public static final li4 d;
    public int a;
    public int b;

    static {
        aa4 aa4Var = new aa4(h2.class, "AbstractFullBox.java");
        c = aa4Var.e(aa4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = aa4Var.e(aa4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = xve.i(byteBuffer);
        this.b = xve.a(byteBuffer.get()) + (xve.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        pp1.r(aa4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        pp1.r(aa4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        zve.f(this.a, byteBuffer);
        zve.e(this.b, byteBuffer);
    }
}
