package defpackage;

import java.nio.ByteBuffer;
public abstract class u4f {
    public final gj7 a(ij7 ij7Var) {
        boolean z;
        ByteBuffer byteBuffer = ij7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        return b(ij7Var, byteBuffer);
    }

    public abstract gj7 b(ij7 ij7Var, ByteBuffer byteBuffer);
}
