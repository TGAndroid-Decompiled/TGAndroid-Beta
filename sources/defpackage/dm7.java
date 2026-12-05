package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class dm7 extends h2 {
    public static final qj4 J;
    public static final qj4 K;
    public static final qj4 L;
    public static final qj4 M;
    public static final qj4 N;
    public static final qj4 O;
    public static final qj4 P;
    public static final qj4 Q;
    public static final qj4 R;
    public static final qj4 S;
    public static final qj4 T;
    public static final qj4 U;
    public static final qj4 V;
    public static final qj4 W;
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
    public yp6 w;
    public long x;
    public int y;

    static {
        ua4 ua4Var = new ua4(dm7.class, "MovieHeaderBox.java");
        J = ua4Var.e(ua4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = ua4Var.e(ua4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = ua4Var.e(ua4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = ua4Var.e(ua4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = ua4Var.e(ua4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        ua4Var.e(ua4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        ua4Var.e(ua4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = ua4Var.e(ua4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = ua4Var.e(ua4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        ua4Var.e(ua4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ua4Var.e(ua4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        ua4Var.e(ua4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = ua4Var.e(ua4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        ua4Var.e(ua4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        ua4Var.e(ua4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ua4Var.e(ua4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        ua4Var.e(ua4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ua4Var.e(ua4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        ua4Var.e(ua4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ua4Var.e(ua4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        ua4Var.e(ua4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ua4Var.e(ua4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = ua4Var.e(ua4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = ua4Var.e(ua4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = ua4Var.e(ua4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        ua4Var.e(ua4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = ua4Var.e(ua4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = ua4Var.e(ua4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = fqe.b(lye.h(byteBuffer));
            this.f = fqe.b(lye.h(byteBuffer));
            this.h = lye.g(byteBuffer);
            this.n = lye.h(byteBuffer);
        } else {
            this.e = fqe.b(lye.g(byteBuffer));
            this.f = fqe.b(lye.g(byteBuffer));
            this.h = lye.g(byteBuffer);
            this.n = lye.g(byteBuffer);
        }
        this.r = lye.d(byteBuffer);
        this.s = lye.e(byteBuffer);
        lye.f(byteBuffer);
        lye.g(byteBuffer);
        lye.g(byteBuffer);
        this.w = yp6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = lye.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(fqe.a(date));
            byteBuffer.putLong(fqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) fqe.a(date));
            byteBuffer.putInt((int) fqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        nye.b(byteBuffer, this.r);
        nye.c(byteBuffer, this.s);
        nye.d(0, byteBuffer);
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
        s6d b = ua4.b(Q, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        cq1.s(ua4.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.s(ua4.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        cq1.s(ua4.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.s(ua4.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        cq1.s(ua4.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        cq1.s(ua4.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        cq1.s(ua4.b(P, this, this));
        return wx6.q(sb, this.x, "]");
    }
}
