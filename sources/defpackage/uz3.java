package defpackage;

import java.nio.ByteBuffer;
public final class uz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final ofa b;
    public volatile byte c = 0;

    public uz3(ofa ofaVar, int i) {
        this.b = ofaVar;
        this.a = i;
    }

    public final int a(int i) {
        ok7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final ok7 b() {
        ThreadLocal threadLocal = d;
        ok7 ok7Var = (ok7) threadLocal.get();
        ok7 ok7Var2 = ok7Var;
        if (ok7Var == null) {
            ?? ipbVar = new ipb();
            threadLocal.set(ipbVar);
            ok7Var2 = ipbVar;
        }
        pk7 pk7Var = (pk7) this.b.a;
        int a = pk7Var.a(6);
        if (a != 0) {
            int i = a + pk7Var.a;
            int i2 = pk7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = pk7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = pk7Var.b;
            ok7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                ok7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ok7Var2.c = i4;
                ok7Var2.d = ok7Var2.b.getShort(i4);
                return ok7Var2;
            }
            ok7Var2.a = 0;
            ok7Var2.c = 0;
            ok7Var2.d = 0;
        }
        return ok7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ok7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        ok7 b2 = b();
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
