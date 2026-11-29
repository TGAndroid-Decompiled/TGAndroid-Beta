package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class uj7 extends h2 {
    public static final tk3 J;
    public static final tk3 K;
    public static final tk3 L;
    public static final tk3 M;
    public static final tk3 N;
    public static final tk3 O;
    public static final tk3 P;
    public static final tk3 Q;
    public static final tk3 R;
    public static final tk3 S;
    public static final tk3 T;
    public static final tk3 U;
    public static final tk3 V;
    public static final tk3 W;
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
    public nn6 w;
    public long x;
    public int y;

    static {
        x94 x94Var = new x94(uj7.class, "MovieHeaderBox.java");
        J = x94Var.e(x94Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = x94Var.e(x94Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = x94Var.e(x94Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = x94Var.e(x94Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = x94Var.e(x94Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        x94Var.e(x94Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        x94Var.e(x94Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = x94Var.e(x94Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = x94Var.e(x94Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        x94Var.e(x94Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        x94Var.e(x94Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        x94Var.e(x94Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = x94Var.e(x94Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        x94Var.e(x94Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        x94Var.e(x94Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        x94Var.e(x94Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        x94Var.e(x94Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        x94Var.e(x94Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        x94Var.e(x94Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        x94Var.e(x94Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        x94Var.e(x94Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        x94Var.e(x94Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = x94Var.e(x94Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = x94Var.e(x94Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = x94Var.e(x94Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        x94Var.e(x94Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = x94Var.e(x94Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = x94Var.e(x94Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = uke.b(jte.h(byteBuffer));
            this.f = uke.b(jte.h(byteBuffer));
            this.h = jte.g(byteBuffer);
            this.n = jte.h(byteBuffer);
        } else {
            this.e = uke.b(jte.g(byteBuffer));
            this.f = uke.b(jte.g(byteBuffer));
            this.h = jte.g(byteBuffer);
            this.n = jte.g(byteBuffer);
        }
        this.r = jte.d(byteBuffer);
        this.s = jte.e(byteBuffer);
        jte.f(byteBuffer);
        jte.g(byteBuffer);
        jte.g(byteBuffer);
        this.w = nn6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = jte.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(uke.a(date));
            byteBuffer.putLong(uke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) uke.a(date));
            byteBuffer.putInt((int) uke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        mte.b(byteBuffer, this.r);
        mte.c(byteBuffer, this.s);
        mte.d(0, byteBuffer);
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
        t1d b = x94.b(Q, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        bq1.r(x94.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        bq1.r(x94.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        bq1.r(x94.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        bq1.r(x94.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        bq1.r(x94.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        bq1.r(x94.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        bq1.r(x94.b(P, this, this));
        return ow6.p(sb, this.x, "]");
    }
}
