package defpackage;

import java.nio.ByteBuffer;
public final class hkc extends o3 {
    public static final mi4 h;
    public static final mi4 n;
    public static final mi4 r;
    public int e;
    public int[] f;

    static {
        ba4 ba4Var = new ba4(hkc.class, "VideoMediaHeaderBox.java");
        h = ba4Var.e(ba4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = ba4Var.e(ba4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        ba4Var.e(ba4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        ba4Var.e(ba4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wve.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = wve.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        yve.d(this.e, byteBuffer);
        for (int i : this.f) {
            yve.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        d4d b = ba4.b(r, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        pp1.r(ba4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        mi4 mi4Var = n;
        pp1.r(ba4.b(mi4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        pp1.r(ba4.b(mi4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        pp1.r(ba4.b(mi4Var, this, this));
        return mm9.k(sb, this.f[2], "]");
    }
}
