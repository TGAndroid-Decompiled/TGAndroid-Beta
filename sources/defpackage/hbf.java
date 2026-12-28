package defpackage;

import java.nio.ByteBuffer;
public final class hbf extends o3 {
    public static final ae3 h;
    public static final ae3 n;
    public static final ae3 r;
    public int e;
    public int[] f;

    static {
        mc4 mc4Var = new mc4(hbf.class, "VideoMediaHeaderBox.java");
        h = mc4Var.e(mc4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = mc4Var.e(mc4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        mc4Var.e(mc4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        mc4Var.e(mc4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lph.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = lph.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mph.d(this.e, byteBuffer);
        for (int i : this.f) {
            mph.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        fha b = mc4.b(r, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        mq1.q(mc4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        ae3 ae3Var = n;
        mq1.q(mc4.b(ae3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        mq1.q(mc4.b(ae3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        mq1.q(mc4.b(ae3Var, this, this));
        return emb.k(sb, this.f[2], "]");
    }
}
