package defpackage;

import java.nio.ByteBuffer;
public final class gnf extends p3 {
    public static final lh3 h;
    public static final lh3 n;
    public static final lh3 r;
    public int e;
    public int[] f;

    static {
        ma4 ma4Var = new ma4(gnf.class, "VideoMediaHeaderBox.java");
        h = ma4Var.e(ma4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = ma4Var.e(ma4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        ma4Var.e(ma4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        ma4Var.e(ma4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = i1i.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = i1i.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        l1i.d(this.e, byteBuffer);
        for (int i : this.f) {
            l1i.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        sca b = ma4.b(r, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        vp1.q(ma4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        lh3 lh3Var = n;
        vp1.q(ma4.b(lh3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        vp1.q(ma4.b(lh3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        vp1.q(ma4.b(lh3Var, this, this));
        return loa.l(sb, this.f[2], "]");
    }
}
