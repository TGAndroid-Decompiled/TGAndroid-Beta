package defpackage;

import java.nio.ByteBuffer;
public final class fic extends o3 {
    public static final tk3 h;
    public static final tk3 n;
    public static final tk3 r;
    public int e;
    public int[] f;

    static {
        x94 x94Var = new x94(fic.class, "VideoMediaHeaderBox.java");
        h = x94Var.e(x94Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = x94Var.e(x94Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        x94Var.e(x94Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        x94Var.e(x94Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = jte.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = jte.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mte.d(this.e, byteBuffer);
        for (int i : this.f) {
            mte.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        t1d b = x94.b(r, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        bq1.r(x94.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        tk3 tk3Var = n;
        bq1.r(x94.b(tk3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        bq1.r(x94.b(tk3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        bq1.r(x94.b(tk3Var, this, this));
        return mk9.l(sb, this.f[2], "]");
    }
}
