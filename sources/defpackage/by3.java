package defpackage;

import java.nio.ByteBuffer;
public final class by3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final nca b;
    public volatile byte c = 0;

    public by3(nca ncaVar, int i) {
        this.b = ncaVar;
        this.a = i;
    }

    public final int a(int i) {
        ii7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final ii7 b() {
        ThreadLocal threadLocal = d;
        ii7 ii7Var = (ii7) threadLocal.get();
        ii7 ii7Var2 = ii7Var;
        if (ii7Var == null) {
            ?? wlbVar = new wlb();
            threadLocal.set(wlbVar);
            ii7Var2 = wlbVar;
        }
        ji7 ji7Var = (ji7) this.b.a;
        int a = ji7Var.a(6);
        if (a != 0) {
            int i = a + ji7Var.a;
            int i2 = ji7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ji7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ji7Var.b;
            ii7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                ii7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ii7Var2.c = i4;
                ii7Var2.d = ii7Var2.b.getShort(i4);
                return ii7Var2;
            }
            ii7Var2.a = 0;
            ii7Var2.c = 0;
            ii7Var2.d = 0;
        }
        return ii7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ii7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        ii7 b2 = b();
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
