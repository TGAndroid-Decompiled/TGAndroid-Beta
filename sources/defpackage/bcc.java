package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class bcc extends h2 {
    public static final xl4 F;
    public static final xl4 G;
    public static final xl4 H;
    public static final xl4 I;
    public static final xl4 J;
    public static final xl4 K;
    public static final xl4 L;
    public static final xl4 M;
    public static final xl4 N;
    public static final xl4 O;
    public static final xl4 P;
    public static final xl4 Q;
    public static final xl4 R;
    public static final xl4 S;
    public static final xl4 T;
    public static final xl4 U;
    public static final xl4 V;
    public static final xl4 W;
    public static final xl4 X;
    public static final xl4 Y;
    public static final xl4 Z;
    public static final xl4 a0;
    public static final xl4 b0;
    public static final xl4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public gs6 x;
    public double y;

    static {
        rb4 rb4Var = new rb4(bcc.class, "TrackHeaderBox.java");
        F = rb4Var.e(rb4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = rb4Var.e(rb4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = rb4Var.e(rb4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = rb4Var.e(rb4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = rb4Var.e(rb4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = rb4Var.e(rb4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = rb4Var.e(rb4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = rb4Var.e(rb4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = rb4Var.e(rb4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = rb4Var.e(rb4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = rb4Var.e(rb4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = rb4Var.e(rb4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = rb4Var.e(rb4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = rb4Var.e(rb4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        rb4Var.e(rb4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        rb4Var.e(rb4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        rb4Var.e(rb4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        rb4Var.e(rb4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = rb4Var.e(rb4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = rb4Var.e(rb4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = rb4Var.e(rb4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        rb4Var.e(rb4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = rb4Var.e(rb4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = rb4Var.e(rb4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = rb4Var.e(rb4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = rb4Var.e(rb4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        rb4Var.e(rb4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = rb4Var.e(rb4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = rb4Var.e(rb4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = zse.b(g1f.h(byteBuffer));
            this.f = zse.b(g1f.h(byteBuffer));
            this.h = g1f.g(byteBuffer);
            g1f.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                km4.j("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = zse.b(g1f.g(byteBuffer));
            this.f = zse.b(g1f.g(byteBuffer));
            this.h = g1f.g(byteBuffer);
            g1f.g(byteBuffer);
            this.n = g1f.g(byteBuffer);
        }
        g1f.g(byteBuffer);
        g1f.g(byteBuffer);
        this.r = g1f.f(byteBuffer);
        this.s = g1f.f(byteBuffer);
        this.w = g1f.e(byteBuffer);
        g1f.f(byteBuffer);
        this.x = gs6.a(byteBuffer);
        this.y = g1f.d(byteBuffer);
        this.E = g1f.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        zha c = rb4.c(O, this, this, byteBuffer);
        bl9.a().getClass();
        bl9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(zse.a(date));
            byteBuffer.putLong(zse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) zse.a(date));
            byteBuffer.putInt((int) zse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        h1f.d(this.r, byteBuffer);
        h1f.d(this.s, byteBuffer);
        h1f.c(byteBuffer, this.w);
        h1f.d(0, byteBuffer);
        this.x.b(byteBuffer);
        h1f.b(byteBuffer, this.y);
        h1f.b(byteBuffer, this.E);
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
        zha b = rb4.b(P, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        ds1.s(rb4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(rb4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        ds1.s(rb4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(rb4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        ds1.s(rb4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        ds1.s(rb4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        ds1.s(rb4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        ds1.s(rb4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        ds1.s(rb4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
