package defpackage;

import java.nio.ByteBuffer;
public final class rwa extends o3 {
    public static final so4 f;
    public static final so4 h;
    public float e;

    static {
        cb4 cb4Var = new cb4(rwa.class, "SoundMediaHeaderBox.java");
        f = cb4Var.e(cb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lze.e(byteBuffer);
        lze.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mze.c(byteBuffer, this.e);
        mze.d(0, byteBuffer);
    }

    public final String toString() {
        uga b = cb4.b(h, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        nq1.s(cb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
