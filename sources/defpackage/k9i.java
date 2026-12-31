package defpackage;

import java.nio.ByteBuffer;
public abstract class k9i {
    public final ij7 a(kj7 kj7Var) {
        boolean z;
        ByteBuffer byteBuffer = kj7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        return b(kj7Var, byteBuffer);
    }

    public abstract ij7 b(kj7 kj7Var, ByteBuffer byteBuffer);
}
