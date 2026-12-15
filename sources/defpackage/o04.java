package defpackage;

import java.nio.ByteBuffer;
public final class o04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final f9d b;
    public volatile byte c = 0;

    public o04(f9d f9dVar, int i) {
        this.b = f9dVar;
        this.a = i;
    }

    public final int a(int i) {
        km7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final km7 b() {
        ThreadLocal threadLocal = d;
        km7 km7Var = (km7) threadLocal.get();
        km7 km7Var2 = km7Var;
        if (km7Var == null) {
            ?? trbVar = new trb();
            threadLocal.set(trbVar);
            km7Var2 = trbVar;
        }
        lm7 lm7Var = (lm7) this.b.a;
        int a = lm7Var.a(6);
        if (a != 0) {
            int i = a + lm7Var.a;
            int i2 = lm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = lm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = lm7Var.b;
            km7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                km7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                km7Var2.c = i4;
                km7Var2.d = km7Var2.b.getShort(i4);
                return km7Var2;
            }
            km7Var2.a = 0;
            km7Var2.c = 0;
            km7Var2.d = 0;
        }
        return km7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        km7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        km7 b2 = b();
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
