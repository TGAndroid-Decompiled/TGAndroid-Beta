package defpackage;

import java.nio.ByteBuffer;
public abstract class q7f {
    public final rk7 a(tk7 tk7Var) {
        boolean z;
        ByteBuffer byteBuffer = tk7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        return b(tk7Var, byteBuffer);
    }

    public abstract rk7 b(tk7 tk7Var, ByteBuffer byteBuffer);
}
