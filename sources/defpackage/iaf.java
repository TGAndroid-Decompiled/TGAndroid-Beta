package defpackage;

import java.nio.ByteBuffer;
public abstract class iaf {
    public final km7 a(mm7 mm7Var) {
        boolean z;
        ByteBuffer byteBuffer = mm7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        return b(mm7Var, byteBuffer);
    }

    public abstract km7 b(mm7 mm7Var, ByteBuffer byteBuffer);
}
