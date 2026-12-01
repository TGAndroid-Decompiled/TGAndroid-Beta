package defpackage;

import java.nio.ByteBuffer;
public abstract class h2 extends z1 {
    public static final mi4 c;
    public static final mi4 d;
    public int a;
    public int b;

    static {
        ba4 ba4Var = new ba4(h2.class, "AbstractFullBox.java");
        c = ba4Var.e(ba4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = ba4Var.e(ba4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = wve.i(byteBuffer);
        this.b = wve.a(byteBuffer.get()) + (wve.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        pp1.r(ba4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        pp1.r(ba4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        yve.f(this.a, byteBuffer);
        yve.e(this.b, byteBuffer);
    }
}
