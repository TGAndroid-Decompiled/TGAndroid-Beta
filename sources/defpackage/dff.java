package defpackage;

import java.nio.ByteBuffer;
public final class dff extends o3 {
    public static final be3 h;
    public static final be3 n;
    public static final be3 r;
    public int e;
    public int[] f;

    static {
        nc4 nc4Var = new nc4(dff.class, "VideoMediaHeaderBox.java");
        h = nc4Var.e(nc4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = nc4Var.e(nc4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        nc4Var.e(nc4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        nc4Var.e(nc4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ysh.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = ysh.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        fth.d(this.e, byteBuffer);
        for (int i : this.f) {
            fth.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        zia b = nc4.b(r, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        oq1.q(nc4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        be3 be3Var = n;
        oq1.q(nc4.b(be3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        oq1.q(nc4.b(be3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        oq1.q(nc4.b(be3Var, this, this));
        return mob.k(sb, this.f[2], "]");
    }
}
