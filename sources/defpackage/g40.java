package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public interface g40 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean c();

    ByteBuffer d();

    void e(e40 e40Var);

    void f(ByteBuffer byteBuffer);

    c40 g(c40 c40Var);

    void h();

    long i(long j);

    boolean isActive();

    void reset();
}
