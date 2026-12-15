package defpackage;

import java.nio.ByteBuffer;
public final class aya extends o3 {
    public static final yl4 f;
    public static final yl4 h;
    public float e;

    static {
        sb4 sb4Var = new sb4(aya.class, "SoundMediaHeaderBox.java");
        f = sb4Var.e(sb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = k1f.e(byteBuffer);
        k1f.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        l1f.c(byteBuffer, this.e);
        l1f.d(0, byteBuffer);
    }

    public final String toString() {
        cia b = sb4.b(h, this, this);
        el9.a().getClass();
        el9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        ds1.s(sb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
