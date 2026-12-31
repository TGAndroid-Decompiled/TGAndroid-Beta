package defpackage;

import java.nio.ByteBuffer;
public abstract class e2h {
    public static ByteBuffer a(qw7 qw7Var) {
        boolean z;
        ByteBuffer byteBuffer = qw7Var.b;
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining() + 9);
        allocate.put((byte) ((qw7Var.a << 3) | 2));
        int remaining = byteBuffer.remaining();
        boolean z2 = true;
        if (remaining > 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        int i = remaining;
        int i2 = 0;
        do {
            i2++;
            i >>= 7;
        } while (i != 0);
        ByteBuffer allocate2 = ByteBuffer.allocate(i2);
        if (i2 >= 8) {
            z2 = false;
        }
        a7i.q(z2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (byte) (remaining & 127);
            remaining >>= 7;
            if (remaining != 0) {
                i4 |= 128;
            }
            allocate2.put((byte) i4);
        }
        allocate2.flip();
        allocate.put(allocate2);
        allocate.put(byteBuffer.duplicate());
        allocate.flip();
        return allocate;
    }
}
