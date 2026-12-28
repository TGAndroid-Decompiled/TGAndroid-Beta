package defpackage;

import java.nio.ByteBuffer;
public final class l14 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final fha b;
    public volatile byte c = 0;

    public l14(fha fhaVar, int i) {
        this.b = fhaVar;
        this.a = i;
    }

    public final int a(int i) {
        mm7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final mm7 b() {
        ThreadLocal threadLocal = d;
        mm7 mm7Var = (mm7) threadLocal.get();
        mm7 mm7Var2 = mm7Var;
        if (mm7Var == null) {
            ?? gdeVar = new gde();
            threadLocal.set(gdeVar);
            mm7Var2 = gdeVar;
        }
        nm7 nm7Var = (nm7) this.b.b;
        int a = nm7Var.a(6);
        if (a != 0) {
            int i = a + nm7Var.a;
            int i2 = nm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = nm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = nm7Var.b;
            mm7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                mm7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                mm7Var2.c = i4;
                mm7Var2.d = mm7Var2.b.getShort(i4);
                return mm7Var2;
            }
            mm7Var2.a = 0;
            mm7Var2.c = 0;
            mm7Var2.d = 0;
        }
        return mm7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        mm7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        mm7 b2 = b();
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
