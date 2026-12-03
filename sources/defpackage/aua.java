package defpackage;

import java.nio.ByteBuffer;
public final class aua extends o3 {
    public static final gj4 f;
    public static final gj4 h;
    public float e;

    static {
        va4 va4Var = new va4(aua.class, "SoundMediaHeaderBox.java");
        f = va4Var.e(va4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = uwe.e(byteBuffer);
        uwe.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        wwe.c(byteBuffer, this.e);
        wwe.d(0, byteBuffer);
    }

    public final String toString() {
        d5d b = va4.b(h, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        dq1.r(va4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
