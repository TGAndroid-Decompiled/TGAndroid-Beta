package defpackage;

import java.nio.ByteBuffer;
public final class mra extends p3 {
    public static final lh3 f;
    public static final lh3 h;
    public float e;

    static {
        ma4 ma4Var = new ma4(mra.class, "SoundMediaHeaderBox.java");
        f = ma4Var.e(ma4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = i1i.e(byteBuffer);
        i1i.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        l1i.c(byteBuffer, this.e);
        l1i.d(0, byteBuffer);
    }

    public final String toString() {
        sca b = ma4.b(h, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        vp1.q(ma4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
