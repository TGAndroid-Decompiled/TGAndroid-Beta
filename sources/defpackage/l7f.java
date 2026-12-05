package defpackage;

import java.nio.ByteBuffer;
public abstract class l7f {
    public final lk7 a(nk7 nk7Var) {
        boolean z;
        ByteBuffer byteBuffer = nk7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        return b(nk7Var, byteBuffer);
    }

    public abstract lk7 b(nk7 nk7Var, ByteBuffer byteBuffer);
}
