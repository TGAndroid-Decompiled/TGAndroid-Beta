package defpackage;

import java.nio.ByteBuffer;
public abstract class g2 extends y1 {
    public static final br4 c;
    public static final br4 d;
    public int a;
    public int b;

    static {
        ff4 ff4Var = new ff4(g2.class, "AbstractFullBox.java");
        c = ff4Var.e(ff4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = ff4Var.e(ff4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = dcf.i(byteBuffer);
        this.b = dcf.a(byteBuffer.get()) + (dcf.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        fr1.q(ff4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        fr1.q(ff4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        hcf.f(this.a, byteBuffer);
        hcf.e(this.b, byteBuffer);
    }
}
