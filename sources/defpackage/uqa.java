package defpackage;

import java.nio.ByteBuffer;
public final class uqa extends o3 {
    public static final ui4 f;
    public static final ui4 h;
    public float e;

    static {
        d94 d94Var = new d94(uqa.class, "SoundMediaHeaderBox.java");
        f = d94Var.e(d94Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wse.e(byteBuffer);
        wse.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        xse.c(byteBuffer, this.e);
        xse.d(0, byteBuffer);
    }

    public final String toString() {
        i1d b = d94.b(h, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        dp1.r(d94.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
