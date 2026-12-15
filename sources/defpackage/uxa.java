package defpackage;

import java.nio.ByteBuffer;
public final class uxa extends o3 {
    public static final vl4 f;
    public static final vl4 h;
    public float e;

    static {
        pb4 pb4Var = new pb4(uxa.class, "SoundMediaHeaderBox.java");
        f = pb4Var.e(pb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = w0f.e(byteBuffer);
        w0f.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        x0f.c(byteBuffer, this.e);
        x0f.d(0, byteBuffer);
    }

    public final String toString() {
        wha b = pb4.b(h, this, this);
        yk9.a().getClass();
        yk9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        ds1.s(pb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
