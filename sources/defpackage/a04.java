package defpackage;

import java.nio.ByteBuffer;
public final class a04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final k7d b;
    public volatile byte c = 0;

    public a04(k7d k7dVar, int i) {
        this.b = k7dVar;
        this.a = i;
    }

    public final int a(int i) {
        nl7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final nl7 b() {
        ThreadLocal threadLocal = d;
        nl7 nl7Var = (nl7) threadLocal.get();
        nl7 nl7Var2 = nl7Var;
        if (nl7Var == null) {
            ?? iqbVar = new iqb();
            threadLocal.set(iqbVar);
            nl7Var2 = iqbVar;
        }
        ol7 ol7Var = (ol7) this.b.a;
        int a = ol7Var.a(6);
        if (a != 0) {
            int i = a + ol7Var.a;
            int i2 = ol7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ol7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ol7Var.b;
            nl7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                nl7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                nl7Var2.c = i4;
                nl7Var2.d = nl7Var2.b.getShort(i4);
                return nl7Var2;
            }
            nl7Var2.a = 0;
            nl7Var2.c = 0;
            nl7Var2.d = 0;
        }
        return nl7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        nl7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        nl7 b2 = b();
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
