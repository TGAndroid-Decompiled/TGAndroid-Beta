package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class cn7 extends h2 {
    public static final fj4 J;
    public static final fj4 K;
    public static final fj4 L;
    public static final fj4 M;
    public static final fj4 N;
    public static final fj4 O;
    public static final fj4 P;
    public static final fj4 Q;
    public static final fj4 R;
    public static final fj4 S;
    public static final fj4 T;
    public static final fj4 U;
    public static final fj4 V;
    public static final fj4 W;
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
    public kr6 w;
    public long x;
    public int y;

    static {
        bb4 bb4Var = new bb4(cn7.class, "MovieHeaderBox.java");
        J = bb4Var.e(bb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = bb4Var.e(bb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = bb4Var.e(bb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = bb4Var.e(bb4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = bb4Var.e(bb4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        bb4Var.e(bb4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        bb4Var.e(bb4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = bb4Var.e(bb4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = bb4Var.e(bb4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        bb4Var.e(bb4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bb4Var.e(bb4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        bb4Var.e(bb4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = bb4Var.e(bb4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        bb4Var.e(bb4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        bb4Var.e(bb4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bb4Var.e(bb4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        bb4Var.e(bb4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bb4Var.e(bb4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        bb4Var.e(bb4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bb4Var.e(bb4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        bb4Var.e(bb4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bb4Var.e(bb4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = bb4Var.e(bb4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = bb4Var.e(bb4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = bb4Var.e(bb4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        bb4Var.e(bb4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = bb4Var.e(bb4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = bb4Var.e(bb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = vqe.b(cze.h(byteBuffer));
            this.f = vqe.b(cze.h(byteBuffer));
            this.h = cze.g(byteBuffer);
            this.n = cze.h(byteBuffer);
        } else {
            this.e = vqe.b(cze.g(byteBuffer));
            this.f = vqe.b(cze.g(byteBuffer));
            this.h = cze.g(byteBuffer);
            this.n = cze.g(byteBuffer);
        }
        this.r = cze.d(byteBuffer);
        this.s = cze.e(byteBuffer);
        cze.f(byteBuffer);
        cze.g(byteBuffer);
        cze.g(byteBuffer);
        this.w = kr6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = cze.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(vqe.a(date));
            byteBuffer.putLong(vqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) vqe.a(date));
            byteBuffer.putInt((int) vqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        dze.b(byteBuffer, this.r);
        dze.c(byteBuffer, this.s);
        dze.d(0, byteBuffer);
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
        mga b = bb4.b(Q, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        kq1.s(bb4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        kq1.s(bb4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        kq1.s(bb4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        kq1.s(bb4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        kq1.s(bb4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        kq1.s(bb4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        kq1.s(bb4.b(P, this, this));
        return xz6.p(sb, this.x, "]");
    }
}
