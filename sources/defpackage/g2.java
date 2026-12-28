package defpackage;

import java.nio.ByteBuffer;
public abstract class g2 extends y1 {
    public static final ae3 c;
    public static final ae3 d;
    public int a;
    public int b;

    static {
        mc4 mc4Var = new mc4(g2.class, "AbstractFullBox.java");
        c = mc4Var.e(mc4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = mc4Var.e(mc4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = lph.i(byteBuffer);
        this.b = lph.a(byteBuffer.get()) + (lph.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        mq1.q(mc4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        mq1.q(mc4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        mph.f(this.a, byteBuffer);
        mph.e(this.b, byteBuffer);
    }
}
