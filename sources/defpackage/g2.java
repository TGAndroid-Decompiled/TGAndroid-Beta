package defpackage;

import java.nio.ByteBuffer;
public abstract class g2 extends y1 {
    public static final sp4 c;
    public static final sp4 d;
    public int a;
    public int b;

    static {
        hg4 hg4Var = new hg4(g2.class, "AbstractFullBox.java");
        c = hg4Var.e(hg4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = hg4Var.e(hg4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = ldf.i(byteBuffer);
        this.b = ldf.a(byteBuffer.get()) + (ldf.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        bs1.q(hg4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        bs1.q(hg4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        odf.f(this.a, byteBuffer);
        odf.e(this.b, byteBuffer);
    }
}
