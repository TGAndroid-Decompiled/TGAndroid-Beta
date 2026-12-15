package defpackage;

import java.nio.ByteBuffer;
public final class r04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final s9d b;
    public volatile byte c = 0;

    public r04(s9d s9dVar, int i) {
        this.b = s9dVar;
        this.a = i;
    }

    public final int a(int i) {
        qm7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final qm7 b() {
        ThreadLocal threadLocal = d;
        qm7 qm7Var = (qm7) threadLocal.get();
        qm7 qm7Var2 = qm7Var;
        if (qm7Var == null) {
            ?? hsbVar = new hsb();
            threadLocal.set(hsbVar);
            qm7Var2 = hsbVar;
        }
        rm7 rm7Var = (rm7) this.b.a;
        int a = rm7Var.a(6);
        if (a != 0) {
            int i = a + rm7Var.a;
            int i2 = rm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = rm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = rm7Var.b;
            qm7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                qm7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                qm7Var2.c = i4;
                qm7Var2.d = qm7Var2.b.getShort(i4);
                return qm7Var2;
            }
            qm7Var2.a = 0;
            qm7Var2.c = 0;
            qm7Var2.d = 0;
        }
        return qm7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        qm7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        qm7 b2 = b();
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
