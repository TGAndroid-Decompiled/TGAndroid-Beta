package defpackage;

import java.nio.ByteBuffer;
public abstract class l8f {
    public final xl7 a(zl7 zl7Var) {
        boolean z;
        ByteBuffer byteBuffer = zl7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        return b(zl7Var, byteBuffer);
    }

    public abstract xl7 b(zl7 zl7Var, ByteBuffer byteBuffer);
}
