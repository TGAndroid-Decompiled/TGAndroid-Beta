package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class co7 extends h2 {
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
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public double r;
    public float s;
    public gs6 w;
    public long x;
    public int y;

    static {
        rb4 rb4Var = new rb4(co7.class, "MovieHeaderBox.java");
        J = rb4Var.e(rb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = rb4Var.e(rb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = rb4Var.e(rb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = rb4Var.e(rb4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = rb4Var.e(rb4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        rb4Var.e(rb4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        rb4Var.e(rb4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = rb4Var.e(rb4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = rb4Var.e(rb4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        rb4Var.e(rb4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        rb4Var.e(rb4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        rb4Var.e(rb4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = rb4Var.e(rb4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        rb4Var.e(rb4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        rb4Var.e(rb4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        rb4Var.e(rb4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        rb4Var.e(rb4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        rb4Var.e(rb4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        rb4Var.e(rb4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        rb4Var.e(rb4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        rb4Var.e(rb4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        rb4Var.e(rb4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = rb4Var.e(rb4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = rb4Var.e(rb4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = rb4Var.e(rb4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        rb4Var.e(rb4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = rb4Var.e(rb4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = rb4Var.e(rb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = zse.b(g1f.h(byteBuffer));
            this.f = zse.b(g1f.h(byteBuffer));
            this.h = g1f.g(byteBuffer);
            this.n = g1f.h(byteBuffer);
        } else {
            this.e = zse.b(g1f.g(byteBuffer));
            this.f = zse.b(g1f.g(byteBuffer));
            this.h = g1f.g(byteBuffer);
            this.n = g1f.g(byteBuffer);
        }
        this.r = g1f.d(byteBuffer);
        this.s = g1f.e(byteBuffer);
        g1f.f(byteBuffer);
        g1f.g(byteBuffer);
        g1f.g(byteBuffer);
        this.w = gs6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = g1f.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(zse.a(date));
            byteBuffer.putLong(zse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) zse.a(date));
            byteBuffer.putInt((int) zse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        h1f.b(byteBuffer, this.r);
        h1f.c(byteBuffer, this.s);
        h1f.d(0, byteBuffer);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        this.w.b(byteBuffer);
        byteBuffer.putInt(this.y);
        byteBuffer.putInt(this.E);
        byteBuffer.putInt(this.F);
        byteBuffer.putInt(this.G);
        byteBuffer.putInt(this.H);
        byteBuffer.putInt(this.I);
        byteBuffer.putInt((int) this.x);
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 32;
        } else {
            j = 20;
        }
        return j + 80;
    }

    public final String toString() {
        zha b = rb4.b(Q, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        ds1.s(rb4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(rb4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.s(rb4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(rb4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        ds1.s(rb4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        ds1.s(rb4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        ds1.s(rb4.b(P, this, this));
        return d37.p(sb, this.x, "]");
    }
}
