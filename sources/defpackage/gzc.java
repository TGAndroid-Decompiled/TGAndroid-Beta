package defpackage;

import java.nio.ByteBuffer;
public final class gzc extends o3 {
    public static final br4 h;
    public static final br4 n;
    public static final br4 r;
    public int e;
    public int[] f;

    static {
        ff4 ff4Var = new ff4(gzc.class, "VideoMediaHeaderBox.java");
        h = ff4Var.e(ff4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = ff4Var.e(ff4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        ff4Var.e(ff4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        ff4Var.e(ff4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = dcf.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = dcf.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        hcf.d(this.e, byteBuffer);
        for (int i : this.f) {
            hcf.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        zpa b = ff4.b(r, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        fr1.q(ff4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        br4 br4Var = n;
        fr1.q(ff4.b(br4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        fr1.q(ff4.b(br4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        fr1.q(ff4.b(br4Var, this, this));
        return cyb.h(sb, this.f[2], "]");
    }
}
