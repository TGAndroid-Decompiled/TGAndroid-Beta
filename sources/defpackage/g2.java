package defpackage;

import java.nio.ByteBuffer;
public abstract class g2 extends y1 {
    public static final zo4 c;
    public static final zo4 d;
    public int a;
    public int b;

    static {
        cg4 cg4Var = new cg4(g2.class, "AbstractFullBox.java");
        c = cg4Var.e(cg4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = cg4Var.e(cg4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = ayg.i(byteBuffer);
        this.b = ayg.a(byteBuffer.get()) + (ayg.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        xr1.q(cg4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        xr1.q(cg4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        dyg.f(this.a, byteBuffer);
        dyg.e(this.b, byteBuffer);
    }
}
