package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class cl7 extends h2 {
    public static final li4 J;
    public static final li4 K;
    public static final li4 L;
    public static final li4 M;
    public static final li4 N;
    public static final li4 O;
    public static final li4 P;
    public static final li4 Q;
    public static final li4 R;
    public static final li4 S;
    public static final li4 T;
    public static final li4 U;
    public static final li4 V;
    public static final li4 W;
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
    public to6 w;
    public long x;
    public int y;

    static {
        aa4 aa4Var = new aa4(cl7.class, "MovieHeaderBox.java");
        J = aa4Var.e(aa4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = aa4Var.e(aa4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = aa4Var.e(aa4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = aa4Var.e(aa4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = aa4Var.e(aa4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        aa4Var.e(aa4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        aa4Var.e(aa4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = aa4Var.e(aa4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = aa4Var.e(aa4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        aa4Var.e(aa4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        aa4Var.e(aa4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        aa4Var.e(aa4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = aa4Var.e(aa4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        aa4Var.e(aa4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        aa4Var.e(aa4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        aa4Var.e(aa4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        aa4Var.e(aa4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        aa4Var.e(aa4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        aa4Var.e(aa4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        aa4Var.e(aa4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        aa4Var.e(aa4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        aa4Var.e(aa4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = aa4Var.e(aa4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = aa4Var.e(aa4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = aa4Var.e(aa4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        aa4Var.e(aa4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = aa4Var.e(aa4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = aa4Var.e(aa4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = rne.b(xve.h(byteBuffer));
            this.f = rne.b(xve.h(byteBuffer));
            this.h = xve.g(byteBuffer);
            this.n = xve.h(byteBuffer);
        } else {
            this.e = rne.b(xve.g(byteBuffer));
            this.f = rne.b(xve.g(byteBuffer));
            this.h = xve.g(byteBuffer);
            this.n = xve.g(byteBuffer);
        }
        this.r = xve.d(byteBuffer);
        this.s = xve.e(byteBuffer);
        xve.f(byteBuffer);
        xve.g(byteBuffer);
        xve.g(byteBuffer);
        this.w = to6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = xve.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(rne.a(date));
            byteBuffer.putLong(rne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) rne.a(date));
            byteBuffer.putInt((int) rne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        zve.b(byteBuffer, this.r);
        zve.c(byteBuffer, this.s);
        zve.d(0, byteBuffer);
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
        e4d b = aa4.b(Q, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        pp1.r(aa4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        pp1.r(aa4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        pp1.r(aa4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        pp1.r(aa4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        pp1.r(aa4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        pp1.r(aa4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        pp1.r(aa4.b(P, this, this));
        return rw6.q(sb, this.x, "]");
    }
}
