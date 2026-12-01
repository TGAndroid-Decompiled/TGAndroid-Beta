package defpackage;

import java.nio.ByteBuffer;
public abstract class r4f {
    public final fj7 a(hj7 hj7Var) {
        boolean z;
        ByteBuffer byteBuffer = hj7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        return b(hj7Var, byteBuffer);
    }

    public abstract fj7 b(hj7 hj7Var, ByteBuffer byteBuffer);
}
