package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class do7 extends h2 {
    public static final yl4 J;
    public static final yl4 K;
    public static final yl4 L;
    public static final yl4 M;
    public static final yl4 N;
    public static final yl4 O;
    public static final yl4 P;
    public static final yl4 Q;
    public static final yl4 R;
    public static final yl4 S;
    public static final yl4 T;
    public static final yl4 U;
    public static final yl4 V;
    public static final yl4 W;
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
    public hs6 w;
    public long x;
    public int y;

    static {
        sb4 sb4Var = new sb4(do7.class, "MovieHeaderBox.java");
        J = sb4Var.e(sb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = sb4Var.e(sb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = sb4Var.e(sb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = sb4Var.e(sb4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = sb4Var.e(sb4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        sb4Var.e(sb4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        sb4Var.e(sb4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = sb4Var.e(sb4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = sb4Var.e(sb4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        sb4Var.e(sb4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        sb4Var.e(sb4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        sb4Var.e(sb4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = sb4Var.e(sb4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        sb4Var.e(sb4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        sb4Var.e(sb4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        sb4Var.e(sb4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        sb4Var.e(sb4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        sb4Var.e(sb4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        sb4Var.e(sb4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        sb4Var.e(sb4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        sb4Var.e(sb4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        sb4Var.e(sb4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = sb4Var.e(sb4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = sb4Var.e(sb4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = sb4Var.e(sb4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        sb4Var.e(sb4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = sb4Var.e(sb4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = sb4Var.e(sb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = bte.b(i1f.h(byteBuffer));
            this.f = bte.b(i1f.h(byteBuffer));
            this.h = i1f.g(byteBuffer);
            this.n = i1f.h(byteBuffer);
        } else {
            this.e = bte.b(i1f.g(byteBuffer));
            this.f = bte.b(i1f.g(byteBuffer));
            this.h = i1f.g(byteBuffer);
            this.n = i1f.g(byteBuffer);
        }
        this.r = i1f.d(byteBuffer);
        this.s = i1f.e(byteBuffer);
        i1f.f(byteBuffer);
        i1f.g(byteBuffer);
        i1f.g(byteBuffer);
        this.w = hs6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = i1f.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(bte.a(date));
            byteBuffer.putLong(bte.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) bte.a(date));
            byteBuffer.putInt((int) bte.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        j1f.b(byteBuffer, this.r);
        j1f.c(byteBuffer, this.s);
        j1f.d(0, byteBuffer);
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
        aia b = sb4.b(Q, this, this);
        cl9.a().getClass();
        cl9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        ds1.s(sb4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(sb4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.s(sb4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(sb4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        ds1.s(sb4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        ds1.s(sb4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        ds1.s(sb4.b(P, this, this));
        return e37.p(sb, this.x, "]");
    }
}
