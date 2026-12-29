package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class c0f extends g2 {
    public static final be3 I;
    public static final be3 J;
    public static final be3 K;
    public static final be3 L;
    public static final be3 M;
    public static final be3 N;
    public static final be3 O;
    public static final be3 P;
    public static final be3 Q;
    public static final be3 R;
    public static final be3 S;
    public static final be3 T;
    public static final be3 U;
    public static final be3 V;
    public static final be3 W;
    public static final be3 X;
    public static final be3 Y;
    public static final be3 Z;
    public static final be3 a0;
    public static final be3 b0;
    public static final be3 c0;
    public static final be3 d0;
    public static final be3 e0;
    public static final be3 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public pt6 x;
    public double y;

    static {
        nc4 nc4Var = new nc4(c0f.class, "TrackHeaderBox.java");
        I = nc4Var.e(nc4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = nc4Var.e(nc4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = nc4Var.e(nc4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = nc4Var.e(nc4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = nc4Var.e(nc4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = nc4Var.e(nc4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = nc4Var.e(nc4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = nc4Var.e(nc4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = nc4Var.e(nc4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = nc4Var.e(nc4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = nc4Var.e(nc4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = nc4Var.e(nc4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = nc4Var.e(nc4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = nc4Var.e(nc4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        nc4Var.e(nc4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        nc4Var.e(nc4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        nc4Var.e(nc4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        nc4Var.e(nc4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = nc4Var.e(nc4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = nc4Var.e(nc4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = nc4Var.e(nc4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        nc4Var.e(nc4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = nc4Var.e(nc4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = nc4Var.e(nc4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = nc4Var.e(nc4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = nc4Var.e(nc4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        nc4Var.e(nc4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = nc4Var.e(nc4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = nc4Var.e(nc4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = fkh.b(ysh.h(byteBuffer));
            this.f = fkh.b(ysh.h(byteBuffer));
            this.h = ysh.g(byteBuffer);
            ysh.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                gn4.h("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = fkh.b(ysh.g(byteBuffer));
            this.f = fkh.b(ysh.g(byteBuffer));
            this.h = ysh.g(byteBuffer);
            ysh.g(byteBuffer);
            this.n = ysh.g(byteBuffer);
        }
        ysh.g(byteBuffer);
        ysh.g(byteBuffer);
        this.r = ysh.f(byteBuffer);
        this.s = ysh.f(byteBuffer);
        this.w = ysh.e(byteBuffer);
        ysh.f(byteBuffer);
        this.x = pt6.a(byteBuffer);
        this.y = ysh.d(byteBuffer);
        this.H = ysh.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        zia c = nc4.c(R, this, this, byteBuffer);
        zl9.a().getClass();
        zl9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(fkh.a(date));
            byteBuffer.putLong(fkh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) fkh.a(date));
            byteBuffer.putInt((int) fkh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        fth.d(this.r, byteBuffer);
        fth.d(this.s, byteBuffer);
        fth.c(byteBuffer, this.w);
        fth.d(0, byteBuffer);
        this.x.b(byteBuffer);
        fth.b(byteBuffer, this.y);
        fth.b(byteBuffer, this.H);
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 36;
        } else {
            j = 24;
        }
        return j + 60;
    }

    public final String toString() {
        zia b = nc4.b(S, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        oq1.q(nc4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        oq1.q(nc4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        oq1.q(nc4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        oq1.q(nc4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        oq1.q(nc4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        oq1.q(nc4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        oq1.q(nc4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        oq1.q(nc4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        oq1.q(nc4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
