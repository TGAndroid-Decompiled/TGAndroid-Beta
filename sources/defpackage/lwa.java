package defpackage;

import java.nio.ByteBuffer;
public final class lwa extends o3 {
    public static final fj4 f;
    public static final fj4 h;
    public float e;

    static {
        bb4 bb4Var = new bb4(lwa.class, "SoundMediaHeaderBox.java");
        f = bb4Var.e(bb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = cze.e(byteBuffer);
        cze.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        dze.c(byteBuffer, this.e);
        dze.d(0, byteBuffer);
    }

    public final String toString() {
        mga b = bb4.b(h, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        kq1.s(bb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
