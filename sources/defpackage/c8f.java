package defpackage;

import java.nio.ByteBuffer;
public abstract class c8f {
    public final kl7 a(ml7 ml7Var) {
        boolean z;
        ByteBuffer byteBuffer = ml7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        return b(ml7Var, byteBuffer);
    }

    public abstract kl7 b(ml7 ml7Var, ByteBuffer byteBuffer);
}
