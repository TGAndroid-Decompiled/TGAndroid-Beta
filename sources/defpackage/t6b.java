package defpackage;

import java.nio.ByteBuffer;
public final class t6b extends o3 {
    public static final sp4 f;
    public static final sp4 h;
    public float e;

    static {
        hg4 hg4Var = new hg4(t6b.class, "SoundMediaHeaderBox.java");
        f = hg4Var.e(hg4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ldf.e(byteBuffer);
        ldf.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        odf.c(byteBuffer, this.e);
        odf.d(0, byteBuffer);
    }

    public final String toString() {
        qqa b = hg4.b(h, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        bs1.q(hg4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
