package defpackage;

import java.nio.ByteBuffer;
public final class mpc extends o3 {
    public static final xl4 h;
    public static final xl4 n;
    public static final xl4 r;
    public int e;
    public int[] f;

    static {
        rb4 rb4Var = new rb4(mpc.class, "VideoMediaHeaderBox.java");
        h = rb4Var.e(rb4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = rb4Var.e(rb4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        rb4Var.e(rb4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        rb4Var.e(rb4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = g1f.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = g1f.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        h1f.d(this.e, byteBuffer);
        for (int i : this.f) {
            h1f.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        zha b = rb4.b(r, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        ds1.s(rb4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        xl4 xl4Var = n;
        ds1.s(rb4.b(xl4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        ds1.s(rb4.b(xl4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        ds1.s(rb4.b(xl4Var, this, this));
        return ps9.k(sb, this.f[2], "]");
    }
}
