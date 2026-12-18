package defpackage;

import java.nio.ByteBuffer;
public abstract class clf {
    public final es7 a(gs7 gs7Var) {
        boolean z;
        ByteBuffer byteBuffer = gs7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        return b(gs7Var, byteBuffer);
    }

    public abstract es7 b(gs7 gs7Var, ByteBuffer byteBuffer);
}
