package defpackage;

import java.nio.ByteBuffer;
public abstract class b7h {
    public final mt7 a(ot7 ot7Var) {
        boolean z;
        ByteBuffer byteBuffer = ot7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        return b(ot7Var, byteBuffer);
    }

    public abstract mt7 b(ot7 ot7Var, ByteBuffer byteBuffer);
}
