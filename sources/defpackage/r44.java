package defpackage;

import java.nio.ByteBuffer;
public final class r44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final qqa b;
    public volatile byte c = 0;

    public r44(qqa qqaVar, int i) {
        this.b = qqaVar;
        this.a = i;
    }

    public final int a(int i) {
        ft7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final ft7 b() {
        ThreadLocal threadLocal = d;
        ft7 ft7Var = (ft7) threadLocal.get();
        ft7 ft7Var2 = ft7Var;
        if (ft7Var == null) {
            ?? d1cVar = new d1c();
            threadLocal.set(d1cVar);
            ft7Var2 = d1cVar;
        }
        gt7 gt7Var = (gt7) this.b.b;
        int a = gt7Var.a(6);
        if (a != 0) {
            int i = a + gt7Var.a;
            int i2 = gt7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = gt7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = gt7Var.b;
            ft7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                ft7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ft7Var2.c = i4;
                ft7Var2.d = ft7Var2.b.getShort(i4);
                return ft7Var2;
            }
            ft7Var2.a = 0;
            ft7Var2.c = 0;
            ft7Var2.d = 0;
        }
        return ft7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ft7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        ft7 b2 = b();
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
