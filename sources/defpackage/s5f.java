package defpackage;

import java.nio.ByteBuffer;
public abstract class s5f {
    public final zj7 a(bk7 bk7Var) {
        boolean z;
        ByteBuffer byteBuffer = bk7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        return b(bk7Var, byteBuffer);
    }

    public abstract zj7 b(bk7 bk7Var, ByteBuffer byteBuffer);
}
