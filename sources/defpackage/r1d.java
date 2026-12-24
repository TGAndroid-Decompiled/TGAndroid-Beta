package defpackage;

import java.nio.ByteBuffer;
public final class r1d extends o3 {
    public static final up4 h;
    public static final up4 n;
    public static final up4 r;
    public int e;
    public int[] f;

    static {
        jg4 jg4Var = new jg4(r1d.class, "VideoMediaHeaderBox.java");
        h = jg4Var.e(jg4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = jg4Var.e(jg4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        jg4Var.e(jg4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        jg4Var.e(jg4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = qef.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = qef.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        uef.d(this.e, byteBuffer);
        for (int i : this.f) {
            uef.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        qra b = jg4.b(r, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        ds1.q(jg4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        up4 up4Var = n;
        ds1.q(jg4.b(up4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        ds1.q(jg4.b(up4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        ds1.q(jg4.b(up4Var, this, this));
        return xyb.i(sb, this.f[2], "]");
    }
}
