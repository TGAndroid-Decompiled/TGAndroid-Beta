package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class iv7 extends g2 {
    public static final up4 M;
    public static final up4 N;
    public static final up4 O;
    public static final up4 P;
    public static final up4 Q;
    public static final up4 R;
    public static final up4 S;
    public static final up4 T;
    public static final up4 U;
    public static final up4 V;
    public static final up4 W;
    public static final up4 X;
    public static final up4 Y;
    public static final up4 Z;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public double r;
    public float s;
    public oz6 w;
    public long x;
    public int y;

    static {
        jg4 jg4Var = new jg4(iv7.class, "MovieHeaderBox.java");
        M = jg4Var.e(jg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = jg4Var.e(jg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = jg4Var.e(jg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = jg4Var.e(jg4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = jg4Var.e(jg4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        jg4Var.e(jg4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        jg4Var.e(jg4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = jg4Var.e(jg4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = jg4Var.e(jg4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        jg4Var.e(jg4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        jg4Var.e(jg4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        jg4Var.e(jg4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = jg4Var.e(jg4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        jg4Var.e(jg4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        jg4Var.e(jg4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        jg4Var.e(jg4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        jg4Var.e(jg4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        jg4Var.e(jg4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        jg4Var.e(jg4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        jg4Var.e(jg4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        jg4Var.e(jg4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        jg4Var.e(jg4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = jg4Var.e(jg4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = jg4Var.e(jg4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = jg4Var.e(jg4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        jg4Var.e(jg4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = jg4Var.e(jg4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = jg4Var.e(jg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = g6f.b(qef.h(byteBuffer));
            this.f = g6f.b(qef.h(byteBuffer));
            this.h = qef.g(byteBuffer);
            this.n = qef.h(byteBuffer);
        } else {
            this.e = g6f.b(qef.g(byteBuffer));
            this.f = g6f.b(qef.g(byteBuffer));
            this.h = qef.g(byteBuffer);
            this.n = qef.g(byteBuffer);
        }
        this.r = qef.d(byteBuffer);
        this.s = qef.e(byteBuffer);
        qef.f(byteBuffer);
        qef.g(byteBuffer);
        qef.g(byteBuffer);
        this.w = oz6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = qef.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(g6f.a(date));
            byteBuffer.putLong(g6f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) g6f.a(date));
            byteBuffer.putInt((int) g6f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        uef.b(byteBuffer, this.r);
        uef.c(byteBuffer, this.s);
        uef.d(0, byteBuffer);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        this.w.b(byteBuffer);
        byteBuffer.putInt(this.y);
        byteBuffer.putInt(this.H);
        byteBuffer.putInt(this.I);
        byteBuffer.putInt(this.J);
        byteBuffer.putInt(this.K);
        byteBuffer.putInt(this.L);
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
        qra b = jg4.b(T, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        ds1.q(jg4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.q(jg4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.q(jg4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.q(jg4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        ds1.q(jg4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        ds1.q(jg4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        ds1.q(jg4.b(S, this, this));
        return yz6.p(sb, this.x, "]");
    }
}
