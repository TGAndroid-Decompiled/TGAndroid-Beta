package defpackage;

import java.nio.ByteBuffer;
public abstract class i2f {
    public final yh7 a(ai7 ai7Var) {
        boolean z;
        ByteBuffer byteBuffer = ai7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        return b(ai7Var, byteBuffer);
    }

    public abstract yh7 b(ai7 ai7Var, ByteBuffer byteBuffer);
}
