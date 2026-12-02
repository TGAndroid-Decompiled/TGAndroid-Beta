package defpackage;

import java.nio.ByteBuffer;
public final class flc extends o3 {
    public static final gj4 h;
    public static final gj4 n;
    public static final gj4 r;
    public int e;
    public int[] f;

    static {
        va4 va4Var = new va4(flc.class, "VideoMediaHeaderBox.java");
        h = va4Var.e(va4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = va4Var.e(va4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        va4Var.e(va4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        va4Var.e(va4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = vwe.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = vwe.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        xwe.d(this.e, byteBuffer);
        for (int i : this.f) {
            xwe.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        d5d b = va4.b(r, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        cq1.r(va4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        gj4 gj4Var = n;
        cq1.r(va4.b(gj4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        cq1.r(va4.b(gj4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        cq1.r(va4.b(gj4Var, this, this));
        return dn9.l(sb, this.f[2], "]");
    }
}
