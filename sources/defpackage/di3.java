package defpackage;

import java.nio.ByteBuffer;
public final class di3 implements jx7 {
    public static final String b = w05.a;
    public final p16 a;

    public di3(p16 p16Var) {
        this.a = p16Var;
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final void g(at7 at7Var) {
        this.a.g(at7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, v31 v31Var) {
        this.a.h(i, byteBuffer, v31Var);
    }

    @Override
    public final int k(gx4 gx4Var) {
        return this.a.k(gx4Var);
    }
}
