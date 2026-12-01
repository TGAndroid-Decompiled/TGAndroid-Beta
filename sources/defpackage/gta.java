package defpackage;

import java.nio.ByteBuffer;
public final class gta extends o3 {
    public static final mi4 f;
    public static final mi4 h;
    public float e;

    static {
        ba4 ba4Var = new ba4(gta.class, "SoundMediaHeaderBox.java");
        f = ba4Var.e(ba4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wve.e(byteBuffer);
        wve.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        yve.c(byteBuffer, this.e);
        yve.d(0, byteBuffer);
    }

    public final String toString() {
        d4d b = ba4.b(h, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        pp1.r(ba4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
