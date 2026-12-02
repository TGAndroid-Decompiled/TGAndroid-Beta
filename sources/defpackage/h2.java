package defpackage;

import java.nio.ByteBuffer;
public abstract class h2 extends z1 {
    public static final gj4 c;
    public static final gj4 d;
    public int a;
    public int b;

    static {
        va4 va4Var = new va4(h2.class, "AbstractFullBox.java");
        c = va4Var.e(va4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = va4Var.e(va4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = vwe.i(byteBuffer);
        this.b = vwe.a(byteBuffer.get()) + (vwe.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        cq1.r(va4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        cq1.r(va4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        xwe.f(this.a, byteBuffer);
        xwe.e(this.b, byteBuffer);
    }
}
