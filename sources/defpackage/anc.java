package defpackage;

import java.nio.ByteBuffer;
public final class anc extends o3 {
    public static final xu4 h;
    public static final xu4 n;
    public static final xu4 r;
    public int e;
    public int[] f;

    static {
        ya4 ya4Var = new ya4(anc.class, "VideoMediaHeaderBox.java");
        h = ya4Var.e(ya4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = ya4Var.e(ya4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        ya4Var.e(ya4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        ya4Var.e(ya4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = pye.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = pye.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        rye.d(this.e, byteBuffer);
        for (int i : this.f) {
            rye.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        z6d b = ya4.b(r, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        iq1.s(ya4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        xu4 xu4Var = n;
        iq1.s(ya4.b(xu4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        iq1.s(ya4.b(xu4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        iq1.s(ya4.b(xu4Var, this, this));
        return to9.l(sb, this.f[2], "]");
    }
}
