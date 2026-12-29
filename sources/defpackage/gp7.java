package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class gp7 extends g2 {
    public static final be3 M;
    public static final be3 N;
    public static final be3 O;
    public static final be3 P;
    public static final be3 Q;
    public static final be3 R;
    public static final be3 S;
    public static final be3 T;
    public static final be3 U;
    public static final be3 V;
    public static final be3 W;
    public static final be3 X;
    public static final be3 Y;
    public static final be3 Z;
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
    public pt6 w;
    public long x;
    public int y;

    static {
        nc4 nc4Var = new nc4(gp7.class, "MovieHeaderBox.java");
        M = nc4Var.e(nc4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = nc4Var.e(nc4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = nc4Var.e(nc4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = nc4Var.e(nc4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = nc4Var.e(nc4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        nc4Var.e(nc4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        nc4Var.e(nc4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = nc4Var.e(nc4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = nc4Var.e(nc4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        nc4Var.e(nc4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        nc4Var.e(nc4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        nc4Var.e(nc4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = nc4Var.e(nc4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        nc4Var.e(nc4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        nc4Var.e(nc4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        nc4Var.e(nc4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        nc4Var.e(nc4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        nc4Var.e(nc4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        nc4Var.e(nc4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        nc4Var.e(nc4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        nc4Var.e(nc4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        nc4Var.e(nc4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = nc4Var.e(nc4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = nc4Var.e(nc4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = nc4Var.e(nc4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        nc4Var.e(nc4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = nc4Var.e(nc4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = nc4Var.e(nc4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = fkh.b(ysh.h(byteBuffer));
            this.f = fkh.b(ysh.h(byteBuffer));
            this.h = ysh.g(byteBuffer);
            this.n = ysh.h(byteBuffer);
        } else {
            this.e = fkh.b(ysh.g(byteBuffer));
            this.f = fkh.b(ysh.g(byteBuffer));
            this.h = ysh.g(byteBuffer);
            this.n = ysh.g(byteBuffer);
        }
        this.r = ysh.d(byteBuffer);
        this.s = ysh.e(byteBuffer);
        ysh.f(byteBuffer);
        ysh.g(byteBuffer);
        ysh.g(byteBuffer);
        this.w = pt6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = ysh.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(fkh.a(date));
            byteBuffer.putLong(fkh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) fkh.a(date));
            byteBuffer.putInt((int) fkh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        fth.b(byteBuffer, this.r);
        fth.c(byteBuffer, this.s);
        fth.d(0, byteBuffer);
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
        zia b = nc4.b(T, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        oq1.q(nc4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        oq1.q(nc4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        oq1.q(nc4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        oq1.q(nc4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        oq1.q(nc4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        oq1.q(nc4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        oq1.q(nc4.b(S, this, this));
        return zt6.r(sb, this.x, "]");
    }
}
