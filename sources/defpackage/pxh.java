package defpackage;

import java.nio.ByteBuffer;
public abstract class pxh {
    public final jm7 a(lm7 lm7Var) {
        boolean z;
        ByteBuffer byteBuffer = lm7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        return b(lm7Var, byteBuffer);
    }

    public abstract jm7 b(lm7 lm7Var, ByteBuffer byteBuffer);
}
