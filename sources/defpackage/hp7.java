package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class hp7 extends h2 {
    public static final gm3 J;
    public static final gm3 K;
    public static final gm3 L;
    public static final gm3 M;
    public static final gm3 N;
    public static final gm3 O;
    public static final gm3 P;
    public static final gm3 Q;
    public static final gm3 R;
    public static final gm3 S;
    public static final gm3 T;
    public static final gm3 U;
    public static final gm3 V;
    public static final gm3 W;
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
    public mt6 w;
    public long x;
    public int y;

    static {
        pb4 pb4Var = new pb4(hp7.class, "MovieHeaderBox.java");
        J = pb4Var.e(pb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = pb4Var.e(pb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = pb4Var.e(pb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = pb4Var.e(pb4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = pb4Var.e(pb4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        pb4Var.e(pb4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        pb4Var.e(pb4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = pb4Var.e(pb4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = pb4Var.e(pb4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        pb4Var.e(pb4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        pb4Var.e(pb4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        pb4Var.e(pb4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = pb4Var.e(pb4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        pb4Var.e(pb4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        pb4Var.e(pb4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        pb4Var.e(pb4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        pb4Var.e(pb4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        pb4Var.e(pb4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        pb4Var.e(pb4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        pb4Var.e(pb4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        pb4Var.e(pb4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        pb4Var.e(pb4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = pb4Var.e(pb4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = pb4Var.e(pb4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = pb4Var.e(pb4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        pb4Var.e(pb4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = pb4Var.e(pb4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = pb4Var.e(pb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = cwe.b(p4f.h(byteBuffer));
            this.f = cwe.b(p4f.h(byteBuffer));
            this.h = p4f.g(byteBuffer);
            this.n = p4f.h(byteBuffer);
        } else {
            this.e = cwe.b(p4f.g(byteBuffer));
            this.f = cwe.b(p4f.g(byteBuffer));
            this.h = p4f.g(byteBuffer);
            this.n = p4f.g(byteBuffer);
        }
        this.r = p4f.d(byteBuffer);
        this.s = p4f.e(byteBuffer);
        p4f.f(byteBuffer);
        p4f.g(byteBuffer);
        p4f.g(byteBuffer);
        this.w = mt6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = p4f.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(cwe.a(date));
            byteBuffer.putLong(cwe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) cwe.a(date));
            byteBuffer.putInt((int) cwe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        r4f.b(byteBuffer, this.r);
        r4f.c(byteBuffer, this.s);
        r4f.d(0, byteBuffer);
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
        yja b = pb4.b(Q, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        xr1.s(pb4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        xr1.s(pb4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        xr1.s(pb4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        xr1.s(pb4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        xr1.s(pb4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        xr1.s(pb4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        xr1.s(pb4.b(P, this, this));
        return j47.p(sb, this.x, "]");
    }
}
