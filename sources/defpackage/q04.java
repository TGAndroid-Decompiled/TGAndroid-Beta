package defpackage;

import java.nio.ByteBuffer;
public final class q04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final o9d b;
    public volatile byte c = 0;

    public q04(o9d o9dVar, int i) {
        this.b = o9dVar;
        this.a = i;
    }

    public final int a(int i) {
        nm7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final nm7 b() {
        ThreadLocal threadLocal = d;
        nm7 nm7Var = (nm7) threadLocal.get();
        nm7 nm7Var2 = nm7Var;
        if (nm7Var == null) {
            ?? asbVar = new asb();
            threadLocal.set(asbVar);
            nm7Var2 = asbVar;
        }
        om7 om7Var = (om7) this.b.a;
        int a = om7Var.a(6);
        if (a != 0) {
            int i = a + om7Var.a;
            int i2 = om7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = om7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = om7Var.b;
            nm7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                nm7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                nm7Var2.c = i4;
                nm7Var2.d = nm7Var2.b.getShort(i4);
                return nm7Var2;
            }
            nm7Var2.a = 0;
            nm7Var2.c = 0;
            nm7Var2.d = 0;
        }
        return nm7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        nm7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        nm7 b2 = b();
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
