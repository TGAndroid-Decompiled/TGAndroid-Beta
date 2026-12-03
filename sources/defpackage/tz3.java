package defpackage;

import java.nio.ByteBuffer;
public final class tz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final gea b;
    public volatile byte c = 0;

    public tz3(gea geaVar, int i) {
        this.b = geaVar;
        this.a = i;
    }

    public final int a(int i) {
        ck7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final ck7 b() {
        ThreadLocal threadLocal = d;
        ck7 ck7Var = (ck7) threadLocal.get();
        ck7 ck7Var2 = ck7Var;
        if (ck7Var == null) {
            ?? unbVar = new unb();
            threadLocal.set(unbVar);
            ck7Var2 = unbVar;
        }
        dk7 dk7Var = (dk7) this.b.a;
        int a = dk7Var.a(6);
        if (a != 0) {
            int i = a + dk7Var.a;
            int i2 = dk7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = dk7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = dk7Var.b;
            ck7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                ck7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ck7Var2.c = i4;
                ck7Var2.d = ck7Var2.b.getShort(i4);
                return ck7Var2;
            }
            ck7Var2.a = 0;
            ck7Var2.c = 0;
            ck7Var2.d = 0;
        }
        return ck7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ck7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        ck7 b2 = b();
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
