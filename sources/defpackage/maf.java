package defpackage;

import java.nio.ByteBuffer;
public abstract class maf {
    public final nm7 a(pm7 pm7Var) {
        boolean z;
        ByteBuffer byteBuffer = pm7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        return b(pm7Var, byteBuffer);
    }

    public abstract nm7 b(pm7 pm7Var, ByteBuffer byteBuffer);
}
