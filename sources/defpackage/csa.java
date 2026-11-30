package defpackage;

import java.nio.ByteBuffer;
public final class csa extends o3 {
    public static final yj3 f;
    public static final yj3 h;
    public float e;

    static {
        f94 f94Var = new f94(csa.class, "SoundMediaHeaderBox.java");
        f = f94Var.e(f94Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = tue.e(byteBuffer);
        tue.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        uue.c(byteBuffer, this.e);
        uue.d(0, byteBuffer);
    }

    public final String toString() {
        a3d b = f94.b(h, this, this);
        qf9.a().getClass();
        qf9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        dp1.r(f94.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
