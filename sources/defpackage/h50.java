package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public interface h50 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean c();

    ByteBuffer d();

    void e(f50 f50Var);

    void f(ByteBuffer byteBuffer);

    d50 g(d50 d50Var);

    void h();

    long i(long j);

    boolean isActive();

    void reset();
}
