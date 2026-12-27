package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class ev7 extends g2 {
    public static final zo4 M;
    public static final zo4 N;
    public static final zo4 O;
    public static final zo4 P;
    public static final zo4 Q;
    public static final zo4 R;
    public static final zo4 S;
    public static final zo4 T;
    public static final zo4 U;
    public static final zo4 V;
    public static final zo4 W;
    public static final zo4 X;
    public static final zo4 Y;
    public static final zo4 Z;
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
    public gz6 w;
    public long x;
    public int y;

    static {
        cg4 cg4Var = new cg4(ev7.class, "MovieHeaderBox.java");
        M = cg4Var.e(cg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = cg4Var.e(cg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = cg4Var.e(cg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = cg4Var.e(cg4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = cg4Var.e(cg4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        cg4Var.e(cg4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        cg4Var.e(cg4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = cg4Var.e(cg4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = cg4Var.e(cg4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        cg4Var.e(cg4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cg4Var.e(cg4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        cg4Var.e(cg4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = cg4Var.e(cg4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        cg4Var.e(cg4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        cg4Var.e(cg4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cg4Var.e(cg4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        cg4Var.e(cg4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cg4Var.e(cg4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        cg4Var.e(cg4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cg4Var.e(cg4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        cg4Var.e(cg4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        cg4Var.e(cg4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = cg4Var.e(cg4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = cg4Var.e(cg4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = cg4Var.e(cg4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        cg4Var.e(cg4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = cg4Var.e(cg4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = cg4Var.e(cg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = spg.b(ayg.h(byteBuffer));
            this.f = spg.b(ayg.h(byteBuffer));
            this.h = ayg.g(byteBuffer);
            this.n = ayg.h(byteBuffer);
        } else {
            this.e = spg.b(ayg.g(byteBuffer));
            this.f = spg.b(ayg.g(byteBuffer));
            this.h = ayg.g(byteBuffer);
            this.n = ayg.g(byteBuffer);
        }
        this.r = ayg.d(byteBuffer);
        this.s = ayg.e(byteBuffer);
        ayg.f(byteBuffer);
        ayg.g(byteBuffer);
        ayg.g(byteBuffer);
        this.w = gz6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = ayg.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(spg.a(date));
            byteBuffer.putLong(spg.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) spg.a(date));
            byteBuffer.putInt((int) spg.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        dyg.b(byteBuffer, this.r);
        dyg.c(byteBuffer, this.s);
        dyg.d(0, byteBuffer);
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
        t5f b = cg4.b(T, this, this);
        lt9.a().getClass();
        lt9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        xr1.q(cg4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        xr1.q(cg4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        xr1.q(cg4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        xr1.q(cg4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        xr1.q(cg4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        xr1.q(cg4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        xr1.q(cg4.b(S, this, this));
        return qz6.q(sb, this.x, "]");
    }
}
