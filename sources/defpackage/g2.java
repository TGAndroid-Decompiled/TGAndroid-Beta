package defpackage;

import java.nio.ByteBuffer;
public abstract class g2 extends y1 {
    public static final up4 c;
    public static final up4 d;
    public int a;
    public int b;

    static {
        jg4 jg4Var = new jg4(g2.class, "AbstractFullBox.java");
        c = jg4Var.e(jg4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = jg4Var.e(jg4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = qef.i(byteBuffer);
        this.b = qef.a(byteBuffer.get()) + (qef.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        ds1.q(jg4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        ds1.q(jg4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        uef.f(this.a, byteBuffer);
        uef.e(this.b, byteBuffer);
    }
}
