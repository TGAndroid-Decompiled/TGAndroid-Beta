package defpackage;

import java.nio.ByteBuffer;
public abstract class h2 extends z1 {
    public static final fj4 c;
    public static final fj4 d;
    public int a;
    public int b;

    static {
        ua4 ua4Var = new ua4(h2.class, "AbstractFullBox.java");
        c = ua4Var.e(ua4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = ua4Var.e(ua4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = uwe.i(byteBuffer);
        this.b = uwe.a(byteBuffer.get()) + (uwe.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        cq1.r(ua4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        cq1.r(ua4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        wwe.f(this.a, byteBuffer);
        wwe.e(this.b, byteBuffer);
    }
}
