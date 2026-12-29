package defpackage;

import java.nio.ByteBuffer;
public abstract class g2 extends y1 {
    public static final be3 c;
    public static final be3 d;
    public int a;
    public int b;

    static {
        nc4 nc4Var = new nc4(g2.class, "AbstractFullBox.java");
        c = nc4Var.e(nc4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = nc4Var.e(nc4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = ysh.i(byteBuffer);
        this.b = ysh.a(byteBuffer.get()) + (ysh.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        oq1.q(nc4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        oq1.q(nc4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        fth.f(this.a, byteBuffer);
        fth.e(this.b, byteBuffer);
    }
}
