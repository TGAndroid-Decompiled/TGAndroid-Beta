package defpackage;

import java.nio.ByteBuffer;
public final class r04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final q9d b;
    public volatile byte c = 0;

    public r04(q9d q9dVar, int i) {
        this.b = q9dVar;
        this.a = i;
    }

    public final int a(int i) {
        om7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final om7 b() {
        ThreadLocal threadLocal = d;
        om7 om7Var = (om7) threadLocal.get();
        om7 om7Var2 = om7Var;
        if (om7Var == null) {
            ?? esbVar = new esb();
            threadLocal.set(esbVar);
            om7Var2 = esbVar;
        }
        pm7 pm7Var = (pm7) this.b.a;
        int a = pm7Var.a(6);
        if (a != 0) {
            int i = a + pm7Var.a;
            int i2 = pm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = pm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = pm7Var.b;
            om7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                om7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                om7Var2.c = i4;
                om7Var2.d = om7Var2.b.getShort(i4);
                return om7Var2;
            }
            om7Var2.a = 0;
            om7Var2.c = 0;
            om7Var2.d = 0;
        }
        return om7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        om7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        om7 b2 = b();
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
