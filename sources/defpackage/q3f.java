package defpackage;

import java.nio.ByteBuffer;
public abstract class q3f {
    public final fi7 a(hi7 hi7Var) {
        boolean z;
        ByteBuffer byteBuffer = hi7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        return b(hi7Var, byteBuffer);
    }

    public abstract fi7 b(hi7 hi7Var, ByteBuffer byteBuffer);
}
