package defpackage;

import java.nio.ByteBuffer;
public final class fpc extends o3 {
    public static final vl4 h;
    public static final vl4 n;
    public static final vl4 r;
    public int e;
    public int[] f;

    static {
        pb4 pb4Var = new pb4(fpc.class, "VideoMediaHeaderBox.java");
        h = pb4Var.e(pb4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = pb4Var.e(pb4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        pb4Var.e(pb4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        pb4Var.e(pb4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = w0f.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = w0f.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        x0f.d(this.e, byteBuffer);
        for (int i : this.f) {
            x0f.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        wha b = pb4.b(r, this, this);
        yk9.a().getClass();
        yk9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        ds1.s(pb4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        vl4 vl4Var = n;
        ds1.s(pb4.b(vl4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        ds1.s(pb4.b(vl4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        ds1.s(pb4.b(vl4Var, this, this));
        return ms9.k(sb, this.f[2], "]");
    }
}
