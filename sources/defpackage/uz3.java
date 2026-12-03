package defpackage;

import java.nio.ByteBuffer;
public final class uz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final hea b;
    public volatile byte c = 0;

    public uz3(hea heaVar, int i) {
        this.b = heaVar;
        this.a = i;
    }

    public final int a(int i) {
        dk7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final dk7 b() {
        ThreadLocal threadLocal = d;
        dk7 dk7Var = (dk7) threadLocal.get();
        dk7 dk7Var2 = dk7Var;
        if (dk7Var == null) {
            ?? vnbVar = new vnb();
            threadLocal.set(vnbVar);
            dk7Var2 = vnbVar;
        }
        ek7 ek7Var = (ek7) this.b.a;
        int a = ek7Var.a(6);
        if (a != 0) {
            int i = a + ek7Var.a;
            int i2 = ek7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ek7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ek7Var.b;
            dk7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                dk7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                dk7Var2.c = i4;
                dk7Var2.d = dk7Var2.b.getShort(i4);
                return dk7Var2;
            }
            dk7Var2.a = 0;
            dk7Var2.c = 0;
            dk7Var2.d = 0;
        }
        return dk7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        dk7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        dk7 b2 = b();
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
