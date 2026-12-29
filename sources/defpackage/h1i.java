package defpackage;

import java.nio.ByteBuffer;
public abstract class h1i {
    public final on7 a(qn7 qn7Var) {
        boolean z;
        ByteBuffer byteBuffer = qn7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        return b(qn7Var, byteBuffer);
    }

    public abstract on7 b(qn7 qn7Var, ByteBuffer byteBuffer);
}
