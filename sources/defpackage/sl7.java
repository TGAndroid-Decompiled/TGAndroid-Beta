package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class sl7 extends h2 {
    public static final gj4 J;
    public static final gj4 K;
    public static final gj4 L;
    public static final gj4 M;
    public static final gj4 N;
    public static final gj4 O;
    public static final gj4 P;
    public static final gj4 Q;
    public static final gj4 R;
    public static final gj4 S;
    public static final gj4 T;
    public static final gj4 U;
    public static final gj4 V;
    public static final gj4 W;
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
    public np6 w;
    public long x;
    public int y;

    static {
        va4 va4Var = new va4(sl7.class, "MovieHeaderBox.java");
        J = va4Var.e(va4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = va4Var.e(va4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = va4Var.e(va4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = va4Var.e(va4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = va4Var.e(va4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        va4Var.e(va4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        va4Var.e(va4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = va4Var.e(va4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = va4Var.e(va4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        va4Var.e(va4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        va4Var.e(va4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        va4Var.e(va4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = va4Var.e(va4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        va4Var.e(va4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        va4Var.e(va4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        va4Var.e(va4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        va4Var.e(va4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        va4Var.e(va4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        va4Var.e(va4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        va4Var.e(va4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        va4Var.e(va4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        va4Var.e(va4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = va4Var.e(va4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = va4Var.e(va4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = va4Var.e(va4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        va4Var.e(va4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = va4Var.e(va4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = va4Var.e(va4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qoe.b(vwe.h(byteBuffer));
            this.f = qoe.b(vwe.h(byteBuffer));
            this.h = vwe.g(byteBuffer);
            this.n = vwe.h(byteBuffer);
        } else {
            this.e = qoe.b(vwe.g(byteBuffer));
            this.f = qoe.b(vwe.g(byteBuffer));
            this.h = vwe.g(byteBuffer);
            this.n = vwe.g(byteBuffer);
        }
        this.r = vwe.d(byteBuffer);
        this.s = vwe.e(byteBuffer);
        vwe.f(byteBuffer);
        vwe.g(byteBuffer);
        vwe.g(byteBuffer);
        this.w = np6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = vwe.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qoe.a(date));
            byteBuffer.putLong(qoe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qoe.a(date));
            byteBuffer.putInt((int) qoe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        xwe.b(byteBuffer, this.r);
        xwe.c(byteBuffer, this.s);
        xwe.d(0, byteBuffer);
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
        d5d b = va4.b(Q, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        cq1.r(va4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.r(va4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        cq1.r(va4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.r(va4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        cq1.r(va4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        cq1.r(va4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        cq1.r(va4.b(P, this, this));
        return ny6.p(sb, this.x, "]");
    }
}
