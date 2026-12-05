package defpackage;

import java.nio.ByteBuffer;
public final class nva extends o3 {
    public static final qj4 f;
    public static final qj4 h;
    public float e;

    static {
        ua4 ua4Var = new ua4(nva.class, "SoundMediaHeaderBox.java");
        f = ua4Var.e(ua4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lye.e(byteBuffer);
        lye.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        nye.c(byteBuffer, this.e);
        nye.d(0, byteBuffer);
    }

    public final String toString() {
        s6d b = ua4.b(h, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        cq1.s(ua4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
