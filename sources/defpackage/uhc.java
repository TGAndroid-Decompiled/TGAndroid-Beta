package defpackage;

import java.nio.ByteBuffer;
public final class uhc extends o3 {
    public static final ui4 h;
    public static final ui4 n;
    public static final ui4 r;
    public int e;
    public int[] f;

    static {
        d94 d94Var = new d94(uhc.class, "VideoMediaHeaderBox.java");
        h = d94Var.e(d94Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = d94Var.e(d94Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        d94Var.e(d94Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        d94Var.e(d94Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wse.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = wse.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        xse.d(this.e, byteBuffer);
        for (int i : this.f) {
            xse.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        i1d b = d94.b(r, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        dp1.r(d94.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        ui4 ui4Var = n;
        dp1.r(d94.b(ui4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        dp1.r(d94.b(ui4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        dp1.r(d94.b(ui4Var, this, this));
        return ck9.l(sb, this.f[2], "]");
    }
}
