package defpackage;

import java.nio.ByteBuffer;
public final class f0d extends o3 {
    public static final sp4 h;
    public static final sp4 n;
    public static final sp4 r;
    public int e;
    public int[] f;

    static {
        hg4 hg4Var = new hg4(f0d.class, "VideoMediaHeaderBox.java");
        h = hg4Var.e(hg4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = hg4Var.e(hg4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        hg4Var.e(hg4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        hg4Var.e(hg4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ldf.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = ldf.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        odf.d(this.e, byteBuffer);
        for (int i : this.f) {
            odf.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        qqa b = hg4.b(r, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        bs1.q(hg4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        sp4 sp4Var = n;
        bs1.q(hg4.b(sp4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        bs1.q(hg4.b(sp4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        bs1.q(hg4.b(sp4Var, this, this));
        return bxb.j(sb, this.f[2], "]");
    }
}
