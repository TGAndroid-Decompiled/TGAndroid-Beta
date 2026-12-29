package defpackage;

import java.nio.ByteBuffer;
public final class eya extends o3 {
    public static final be3 f;
    public static final be3 h;
    public float e;

    static {
        nc4 nc4Var = new nc4(eya.class, "SoundMediaHeaderBox.java");
        f = nc4Var.e(nc4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ysh.e(byteBuffer);
        ysh.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        fth.c(byteBuffer, this.e);
        fth.d(0, byteBuffer);
    }

    public final String toString() {
        zia b = nc4.b(h, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        oq1.q(nc4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
