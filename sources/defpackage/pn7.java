package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class pn7 extends h2 {
    public static final so4 J;
    public static final so4 K;
    public static final so4 L;
    public static final so4 M;
    public static final so4 N;
    public static final so4 O;
    public static final so4 P;
    public static final so4 Q;
    public static final so4 R;
    public static final so4 S;
    public static final so4 T;
    public static final so4 U;
    public static final so4 V;
    public static final so4 W;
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
    public lr6 w;
    public long x;
    public int y;

    static {
        cb4 cb4Var = new cb4(pn7.class, "MovieHeaderBox.java");
        J = cb4Var.e(cb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = cb4Var.e(cb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = cb4Var.e(cb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = cb4Var.e(cb4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = cb4Var.e(cb4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        cb4Var.e(cb4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        cb4Var.e(cb4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = cb4Var.e(cb4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = cb4Var.e(cb4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        cb4Var.e(cb4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cb4Var.e(cb4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        cb4Var.e(cb4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = cb4Var.e(cb4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        cb4Var.e(cb4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        cb4Var.e(cb4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cb4Var.e(cb4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        cb4Var.e(cb4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cb4Var.e(cb4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        cb4Var.e(cb4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cb4Var.e(cb4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        cb4Var.e(cb4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cb4Var.e(cb4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = cb4Var.e(cb4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = cb4Var.e(cb4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = cb4Var.e(cb4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        cb4Var.e(cb4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = cb4Var.e(cb4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = cb4Var.e(cb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = dre.b(lze.h(byteBuffer));
            this.f = dre.b(lze.h(byteBuffer));
            this.h = lze.g(byteBuffer);
            this.n = lze.h(byteBuffer);
        } else {
            this.e = dre.b(lze.g(byteBuffer));
            this.f = dre.b(lze.g(byteBuffer));
            this.h = lze.g(byteBuffer);
            this.n = lze.g(byteBuffer);
        }
        this.r = lze.d(byteBuffer);
        this.s = lze.e(byteBuffer);
        lze.f(byteBuffer);
        lze.g(byteBuffer);
        lze.g(byteBuffer);
        this.w = lr6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = lze.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(dre.a(date));
            byteBuffer.putLong(dre.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) dre.a(date));
            byteBuffer.putInt((int) dre.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        mze.b(byteBuffer, this.r);
        mze.c(byteBuffer, this.s);
        mze.d(0, byteBuffer);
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
        uga b = cb4.b(Q, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        nq1.s(cb4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        nq1.s(cb4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        nq1.s(cb4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        nq1.s(cb4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        nq1.s(cb4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        nq1.s(cb4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        nq1.s(cb4.b(P, this, this));
        return j07.p(sb, this.x, "]");
    }
}
