package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class bk7 extends h2 {
    public static final yj3 J;
    public static final yj3 K;
    public static final yj3 L;
    public static final yj3 M;
    public static final yj3 N;
    public static final yj3 O;
    public static final yj3 P;
    public static final yj3 Q;
    public static final yj3 R;
    public static final yj3 S;
    public static final yj3 T;
    public static final yj3 U;
    public static final yj3 V;
    public static final yj3 W;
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
    public wn6 w;
    public long x;
    public int y;

    static {
        f94 f94Var = new f94(bk7.class, "MovieHeaderBox.java");
        J = f94Var.e(f94Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = f94Var.e(f94Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = f94Var.e(f94Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = f94Var.e(f94Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = f94Var.e(f94Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        f94Var.e(f94Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        f94Var.e(f94Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = f94Var.e(f94Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = f94Var.e(f94Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        f94Var.e(f94Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        f94Var.e(f94Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        f94Var.e(f94Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = f94Var.e(f94Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        f94Var.e(f94Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        f94Var.e(f94Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        f94Var.e(f94Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        f94Var.e(f94Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        f94Var.e(f94Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        f94Var.e(f94Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        f94Var.e(f94Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        f94Var.e(f94Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        f94Var.e(f94Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = f94Var.e(f94Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = f94Var.e(f94Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = f94Var.e(f94Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        f94Var.e(f94Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = f94Var.e(f94Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = f94Var.e(f94Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = gme.b(tue.h(byteBuffer));
            this.f = gme.b(tue.h(byteBuffer));
            this.h = tue.g(byteBuffer);
            this.n = tue.h(byteBuffer);
        } else {
            this.e = gme.b(tue.g(byteBuffer));
            this.f = gme.b(tue.g(byteBuffer));
            this.h = tue.g(byteBuffer);
            this.n = tue.g(byteBuffer);
        }
        this.r = tue.d(byteBuffer);
        this.s = tue.e(byteBuffer);
        tue.f(byteBuffer);
        tue.g(byteBuffer);
        tue.g(byteBuffer);
        this.w = wn6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = tue.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(gme.a(date));
            byteBuffer.putLong(gme.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) gme.a(date));
            byteBuffer.putInt((int) gme.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        uue.b(byteBuffer, this.r);
        uue.c(byteBuffer, this.s);
        uue.d(0, byteBuffer);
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
        a3d b = f94.b(Q, this, this);
        qf9.a().getClass();
        qf9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        dp1.r(f94.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dp1.r(f94.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        dp1.r(f94.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dp1.r(f94.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        dp1.r(f94.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        dp1.r(f94.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        dp1.r(f94.b(P, this, this));
        return uv6.q(sb, this.x, "]");
    }
}
