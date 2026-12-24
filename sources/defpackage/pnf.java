package defpackage;

import java.nio.ByteBuffer;
public abstract class pnf {
    public final qt7 a(st7 st7Var) {
        boolean z;
        ByteBuffer byteBuffer = st7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        return b(st7Var, byteBuffer);
    }

    public abstract qt7 b(st7 st7Var, ByteBuffer byteBuffer);
}
