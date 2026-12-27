package defpackage;

import java.nio.ByteBuffer;
public final class l7b extends o3 {
    public static final zo4 f;
    public static final zo4 h;
    public float e;

    static {
        cg4 cg4Var = new cg4(l7b.class, "SoundMediaHeaderBox.java");
        f = cg4Var.e(cg4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ayg.e(byteBuffer);
        ayg.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        dyg.c(byteBuffer, this.e);
        dyg.d(0, byteBuffer);
    }

    public final String toString() {
        t5f b = cg4.b(h, this, this);
        lt9.a().getClass();
        lt9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        xr1.q(cg4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
