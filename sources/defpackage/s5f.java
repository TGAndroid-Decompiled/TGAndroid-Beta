package defpackage;

import java.nio.ByteBuffer;
public abstract class s5f {
    public final ak7 a(ck7 ck7Var) {
        boolean z;
        ByteBuffer byteBuffer = ck7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        return b(ck7Var, byteBuffer);
    }

    public abstract ak7 b(ck7 ck7Var, ByteBuffer byteBuffer);
}
