package defpackage;

import java.nio.ByteBuffer;
public final class elc extends o3 {
    public static final fj4 h;
    public static final fj4 n;
    public static final fj4 r;
    public int e;
    public int[] f;

    static {
        ua4 ua4Var = new ua4(elc.class, "VideoMediaHeaderBox.java");
        h = ua4Var.e(ua4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = ua4Var.e(ua4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        ua4Var.e(ua4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = uwe.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = uwe.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        wwe.d(this.e, byteBuffer);
        for (int i : this.f) {
            wwe.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        c5d b = ua4.b(r, this, this);
        jh9.a().getClass();
        jh9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        cq1.r(ua4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        fj4 fj4Var = n;
        cq1.r(ua4.b(fj4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        cq1.r(ua4.b(fj4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        cq1.r(ua4.b(fj4Var, this, this));
        return cn9.l(sb, this.f[2], "]");
    }
}
