package defpackage;

import java.nio.ByteBuffer;
public final class r04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final xcd b;
    public volatile byte c = 0;

    public r04(xcd xcdVar, int i) {
        this.b = xcdVar;
        this.a = i;
    }

    public final int a(int i) {
        sn7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final sn7 b() {
        ThreadLocal threadLocal = d;
        sn7 sn7Var = (sn7) threadLocal.get();
        sn7 sn7Var2 = sn7Var;
        if (sn7Var == null) {
            ?? nubVar = new nub();
            threadLocal.set(nubVar);
            sn7Var2 = nubVar;
        }
        tn7 tn7Var = (tn7) this.b.a;
        int a = tn7Var.a(6);
        if (a != 0) {
            int i = a + tn7Var.a;
            int i2 = tn7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = tn7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = tn7Var.b;
            sn7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                sn7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                sn7Var2.c = i4;
                sn7Var2.d = sn7Var2.b.getShort(i4);
                return sn7Var2;
            }
            sn7Var2.a = 0;
            sn7Var2.c = 0;
            sn7Var2.d = 0;
        }
        return sn7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sn7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        sn7 b2 = b();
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
