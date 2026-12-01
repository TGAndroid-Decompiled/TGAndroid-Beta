package defpackage;

import java.nio.ByteBuffer;
public final class ekc extends o3 {
    public static final li4 h;
    public static final li4 n;
    public static final li4 r;
    public int e;
    public int[] f;

    static {
        aa4 aa4Var = new aa4(ekc.class, "VideoMediaHeaderBox.java");
        h = aa4Var.e(aa4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = aa4Var.e(aa4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        aa4Var.e(aa4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        aa4Var.e(aa4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = tve.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = tve.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        vve.d(this.e, byteBuffer);
        for (int i : this.f) {
            vve.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        a4d b = aa4.b(r, this, this);
        rg9.a().getClass();
        rg9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        pp1.r(aa4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        li4 li4Var = n;
        pp1.r(aa4.b(li4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        pp1.r(aa4.b(li4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        pp1.r(aa4.b(li4Var, this, this));
        return jm9.k(sb, this.f[2], "]");
    }
}
