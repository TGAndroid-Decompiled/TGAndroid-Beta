package defpackage;

import java.nio.ByteBuffer;
public abstract class hmf {
    public final ct7 a(et7 et7Var) {
        boolean z;
        ByteBuffer byteBuffer = et7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        return b(et7Var, byteBuffer);
    }

    public abstract ct7 b(et7 et7Var, ByteBuffer byteBuffer);
}
