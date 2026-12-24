package defpackage;

import java.nio.ByteBuffer;
public final class vsc extends o3 {
    public static final gm3 h;
    public static final gm3 n;
    public static final gm3 r;
    public int e;
    public int[] f;

    static {
        pb4 pb4Var = new pb4(vsc.class, "VideoMediaHeaderBox.java");
        h = pb4Var.e(pb4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = pb4Var.e(pb4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        pb4Var.e(pb4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        pb4Var.e(pb4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = q4f.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = q4f.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        s4f.d(this.e, byteBuffer);
        for (int i : this.f) {
            s4f.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        yja b = pb4.b(r, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        xr1.s(pb4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        gm3 gm3Var = n;
        xr1.s(pb4.b(gm3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        xr1.s(pb4.b(gm3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        xr1.s(pb4.b(gm3Var, this, this));
        return nu9.l(sb, this.f[2], "]");
    }
}
