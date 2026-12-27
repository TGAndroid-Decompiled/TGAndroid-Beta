package defpackage;

import java.nio.ByteBuffer;
public final class o44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final t5f b;
    public volatile byte c = 0;

    public o44(t5f t5fVar, int i) {
        this.b = t5fVar;
        this.a = i;
    }

    public final int a(int i) {
        pt7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final pt7 b() {
        ThreadLocal threadLocal = d;
        pt7 pt7Var = (pt7) threadLocal.get();
        pt7 pt7Var2 = pt7Var;
        if (pt7Var == null) {
            ?? oldVar = new old();
            threadLocal.set(oldVar);
            pt7Var2 = oldVar;
        }
        qt7 qt7Var = (qt7) this.b.b;
        int a = qt7Var.a(6);
        if (a != 0) {
            int i = a + qt7Var.a;
            int i2 = qt7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = qt7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = qt7Var.b;
            pt7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                pt7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                pt7Var2.c = i4;
                pt7Var2.d = pt7Var2.b.getShort(i4);
                return pt7Var2;
            }
            pt7Var2.a = 0;
            pt7Var2.c = 0;
            pt7Var2.d = 0;
        }
        return pt7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        pt7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        pt7 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i3 = a2 + b2.a;
            i2 = b2.b.getInt(b2.b.getInt(i3) + i3);
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append(Integer.toHexString(a(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
