package defpackage;

import java.nio.ByteBuffer;
public final class mnc extends o3 {
    public static final fj4 h;
    public static final fj4 n;
    public static final fj4 r;
    public int e;
    public int[] f;

    static {
        bb4 bb4Var = new bb4(mnc.class, "VideoMediaHeaderBox.java");
        h = bb4Var.e(bb4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = bb4Var.e(bb4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        bb4Var.e(bb4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        bb4Var.e(bb4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = cze.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = cze.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        dze.d(this.e, byteBuffer);
        for (int i : this.f) {
            dze.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        mga b = bb4.b(r, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        kq1.s(bb4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        fj4 fj4Var = n;
        kq1.s(bb4.b(fj4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        kq1.s(bb4.b(fj4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        kq1.s(bb4.b(fj4Var, this, this));
        return gp9.l(sb, this.f[2], "]");
    }
}
