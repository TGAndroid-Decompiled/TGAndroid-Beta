package defpackage;

import java.nio.ByteBuffer;
public final class t44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final qra b;
    public volatile byte c = 0;

    public t44(qra qraVar, int i) {
        this.b = qraVar;
        this.a = i;
    }

    public final int a(int i) {
        tt7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final tt7 b() {
        ThreadLocal threadLocal = d;
        tt7 tt7Var = (tt7) threadLocal.get();
        tt7 tt7Var2 = tt7Var;
        if (tt7Var == null) {
            ?? j2cVar = new j2c();
            threadLocal.set(j2cVar);
            tt7Var2 = j2cVar;
        }
        ut7 ut7Var = (ut7) this.b.b;
        int a = ut7Var.a(6);
        if (a != 0) {
            int i = a + ut7Var.a;
            int i2 = ut7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ut7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ut7Var.b;
            tt7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                tt7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                tt7Var2.c = i4;
                tt7Var2.d = tt7Var2.b.getShort(i4);
                return tt7Var2;
            }
            tt7Var2.a = 0;
            tt7Var2.c = 0;
            tt7Var2.d = 0;
        }
        return tt7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        tt7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        tt7 b2 = b();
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
