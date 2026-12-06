package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class jm7 extends h2 {
    public static final xu4 J;
    public static final xu4 K;
    public static final xu4 L;
    public static final xu4 M;
    public static final xu4 N;
    public static final xu4 O;
    public static final xu4 P;
    public static final xu4 Q;
    public static final xu4 R;
    public static final xu4 S;
    public static final xu4 T;
    public static final xu4 U;
    public static final xu4 V;
    public static final xu4 W;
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
    public eq6 w;
    public long x;
    public int y;

    static {
        ya4 ya4Var = new ya4(jm7.class, "MovieHeaderBox.java");
        J = ya4Var.e(ya4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = ya4Var.e(ya4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = ya4Var.e(ya4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = ya4Var.e(ya4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = ya4Var.e(ya4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        ya4Var.e(ya4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        ya4Var.e(ya4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = ya4Var.e(ya4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = ya4Var.e(ya4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        ya4Var.e(ya4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ya4Var.e(ya4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        ya4Var.e(ya4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = ya4Var.e(ya4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        ya4Var.e(ya4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        ya4Var.e(ya4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ya4Var.e(ya4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        ya4Var.e(ya4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ya4Var.e(ya4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        ya4Var.e(ya4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ya4Var.e(ya4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        ya4Var.e(ya4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ya4Var.e(ya4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = ya4Var.e(ya4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = ya4Var.e(ya4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = ya4Var.e(ya4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        ya4Var.e(ya4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = ya4Var.e(ya4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = ya4Var.e(ya4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = kqe.b(pye.h(byteBuffer));
            this.f = kqe.b(pye.h(byteBuffer));
            this.h = pye.g(byteBuffer);
            this.n = pye.h(byteBuffer);
        } else {
            this.e = kqe.b(pye.g(byteBuffer));
            this.f = kqe.b(pye.g(byteBuffer));
            this.h = pye.g(byteBuffer);
            this.n = pye.g(byteBuffer);
        }
        this.r = pye.d(byteBuffer);
        this.s = pye.e(byteBuffer);
        pye.f(byteBuffer);
        pye.g(byteBuffer);
        pye.g(byteBuffer);
        this.w = eq6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = pye.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(kqe.a(date));
            byteBuffer.putLong(kqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) kqe.a(date));
            byteBuffer.putInt((int) kqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        rye.b(byteBuffer, this.r);
        rye.c(byteBuffer, this.s);
        rye.d(0, byteBuffer);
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
        z6d b = ya4.b(Q, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        iq1.s(ya4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        iq1.s(ya4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        iq1.s(ya4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        iq1.s(ya4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        iq1.s(ya4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        iq1.s(ya4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        iq1.s(ya4.b(P, this, this));
        return ez6.p(sb, this.x, "]");
    }
}
