package defpackage;

import java.nio.ByteBuffer;
public final class hta extends o3 {
    public static final li4 f;
    public static final li4 h;
    public float e;

    static {
        aa4 aa4Var = new aa4(hta.class, "SoundMediaHeaderBox.java");
        f = aa4Var.e(aa4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = xve.e(byteBuffer);
        xve.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        zve.c(byteBuffer, this.e);
        zve.d(0, byteBuffer);
    }

    public final String toString() {
        e4d b = aa4.b(h, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        pp1.r(aa4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
