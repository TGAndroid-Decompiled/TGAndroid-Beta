package defpackage;

import java.nio.ByteBuffer;
public final class dra extends o3 {
    public static final tk3 f;
    public static final tk3 h;
    public float e;

    static {
        x94 x94Var = new x94(dra.class, "SoundMediaHeaderBox.java");
        f = x94Var.e(x94Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = jte.e(byteBuffer);
        jte.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mte.c(byteBuffer, this.e);
        mte.d(0, byteBuffer);
    }

    public final String toString() {
        t1d b = x94.b(h, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        bq1.r(x94.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
