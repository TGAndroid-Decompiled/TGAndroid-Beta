package defpackage;

import java.nio.ByteBuffer;
public abstract class kaf {
    public final lm7 a(nm7 nm7Var) {
        boolean z;
        ByteBuffer byteBuffer = nm7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        return b(nm7Var, byteBuffer);
    }

    public abstract lm7 b(nm7 nm7Var, ByteBuffer byteBuffer);
}
