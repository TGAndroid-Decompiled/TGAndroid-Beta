package defpackage;

import java.nio.ByteBuffer;
public final class s7b extends o3 {
    public static final up4 f;
    public static final up4 h;
    public float e;

    static {
        jg4 jg4Var = new jg4(s7b.class, "SoundMediaHeaderBox.java");
        f = jg4Var.e(jg4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = qef.e(byteBuffer);
        qef.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        uef.c(byteBuffer, this.e);
        uef.d(0, byteBuffer);
    }

    public final String toString() {
        qra b = jg4.b(h, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        ds1.q(jg4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
