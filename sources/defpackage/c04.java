package defpackage;

import java.nio.ByteBuffer;
public final class c04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final t7d b;
    public volatile byte c = 0;

    public c04(t7d t7dVar, int i) {
        this.b = t7dVar;
        this.a = i;
    }

    public final int a(int i) {
        am7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final am7 b() {
        ThreadLocal threadLocal = d;
        am7 am7Var = (am7) threadLocal.get();
        am7 am7Var2 = am7Var;
        if (am7Var == null) {
            ?? mqbVar = new mqb();
            threadLocal.set(mqbVar);
            am7Var2 = mqbVar;
        }
        bm7 bm7Var = (bm7) this.b.a;
        int a = bm7Var.a(6);
        if (a != 0) {
            int i = a + bm7Var.a;
            int i2 = bm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = bm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = bm7Var.b;
            am7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                am7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                am7Var2.c = i4;
                am7Var2.d = am7Var2.b.getShort(i4);
                return am7Var2;
            }
            am7Var2.a = 0;
            am7Var2.c = 0;
            am7Var2.d = 0;
        }
        return am7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        am7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        am7 b2 = b();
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
