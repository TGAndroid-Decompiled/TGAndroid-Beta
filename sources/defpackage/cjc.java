package defpackage;

import java.nio.ByteBuffer;
public final class cjc extends o3 {
    public static final yj3 h;
    public static final yj3 n;
    public static final yj3 r;
    public int e;
    public int[] f;

    static {
        f94 f94Var = new f94(cjc.class, "VideoMediaHeaderBox.java");
        h = f94Var.e(f94Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = f94Var.e(f94Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        f94Var.e(f94Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        f94Var.e(f94Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = tue.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = tue.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        uue.d(this.e, byteBuffer);
        for (int i : this.f) {
            uue.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        a3d b = f94.b(r, this, this);
        qf9.a().getClass();
        qf9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        dp1.r(f94.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        yj3 yj3Var = n;
        dp1.r(f94.b(yj3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        dp1.r(f94.b(yj3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        dp1.r(f94.b(yj3Var, this, this));
        return jl9.k(sb, this.f[2], "]");
    }
}
