package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class cl7 extends h2 {
    public static final mi4 J;
    public static final mi4 K;
    public static final mi4 L;
    public static final mi4 M;
    public static final mi4 N;
    public static final mi4 O;
    public static final mi4 P;
    public static final mi4 Q;
    public static final mi4 R;
    public static final mi4 S;
    public static final mi4 T;
    public static final mi4 U;
    public static final mi4 V;
    public static final mi4 W;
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
    public uo6 w;
    public long x;
    public int y;

    static {
        ba4 ba4Var = new ba4(cl7.class, "MovieHeaderBox.java");
        J = ba4Var.e(ba4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = ba4Var.e(ba4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = ba4Var.e(ba4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = ba4Var.e(ba4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = ba4Var.e(ba4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        ba4Var.e(ba4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        ba4Var.e(ba4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = ba4Var.e(ba4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = ba4Var.e(ba4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        ba4Var.e(ba4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ba4Var.e(ba4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        ba4Var.e(ba4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = ba4Var.e(ba4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        ba4Var.e(ba4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        ba4Var.e(ba4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ba4Var.e(ba4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        ba4Var.e(ba4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ba4Var.e(ba4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        ba4Var.e(ba4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ba4Var.e(ba4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        ba4Var.e(ba4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ba4Var.e(ba4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = ba4Var.e(ba4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = ba4Var.e(ba4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = ba4Var.e(ba4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        ba4Var.e(ba4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = ba4Var.e(ba4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = ba4Var.e(ba4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qne.b(wve.h(byteBuffer));
            this.f = qne.b(wve.h(byteBuffer));
            this.h = wve.g(byteBuffer);
            this.n = wve.h(byteBuffer);
        } else {
            this.e = qne.b(wve.g(byteBuffer));
            this.f = qne.b(wve.g(byteBuffer));
            this.h = wve.g(byteBuffer);
            this.n = wve.g(byteBuffer);
        }
        this.r = wve.d(byteBuffer);
        this.s = wve.e(byteBuffer);
        wve.f(byteBuffer);
        wve.g(byteBuffer);
        wve.g(byteBuffer);
        this.w = uo6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = wve.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qne.a(date));
            byteBuffer.putLong(qne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qne.a(date));
            byteBuffer.putInt((int) qne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        yve.b(byteBuffer, this.r);
        yve.c(byteBuffer, this.s);
        yve.d(0, byteBuffer);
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
        d4d b = ba4.b(Q, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        pp1.r(ba4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        pp1.r(ba4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        pp1.r(ba4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        pp1.r(ba4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        pp1.r(ba4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        pp1.r(ba4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        pp1.r(ba4.b(P, this, this));
        return sw6.q(sb, this.x, "]");
    }
}
