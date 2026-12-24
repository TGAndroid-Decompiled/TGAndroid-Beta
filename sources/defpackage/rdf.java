package defpackage;

import java.nio.ByteBuffer;
public abstract class rdf {
    public final pn7 a(rn7 rn7Var) {
        boolean z;
        ByteBuffer byteBuffer = rn7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        return b(rn7Var, byteBuffer);
    }

    public abstract pn7 b(rn7 rn7Var, ByteBuffer byteBuffer);
}
