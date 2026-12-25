package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class uu7 extends g2 {
    public static final sp4 M;
    public static final sp4 N;
    public static final sp4 O;
    public static final sp4 P;
    public static final sp4 Q;
    public static final sp4 R;
    public static final sp4 S;
    public static final sp4 T;
    public static final sp4 U;
    public static final sp4 V;
    public static final sp4 W;
    public static final sp4 X;
    public static final sp4 Y;
    public static final sp4 Z;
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
    public zy6 w;
    public long x;
    public int y;

    static {
        hg4 hg4Var = new hg4(uu7.class, "MovieHeaderBox.java");
        M = hg4Var.e(hg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = hg4Var.e(hg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = hg4Var.e(hg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = hg4Var.e(hg4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = hg4Var.e(hg4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        hg4Var.e(hg4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        hg4Var.e(hg4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = hg4Var.e(hg4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = hg4Var.e(hg4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        hg4Var.e(hg4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        hg4Var.e(hg4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        hg4Var.e(hg4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = hg4Var.e(hg4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        hg4Var.e(hg4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        hg4Var.e(hg4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        hg4Var.e(hg4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        hg4Var.e(hg4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        hg4Var.e(hg4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        hg4Var.e(hg4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        hg4Var.e(hg4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        hg4Var.e(hg4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        hg4Var.e(hg4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = hg4Var.e(hg4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = hg4Var.e(hg4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = hg4Var.e(hg4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        hg4Var.e(hg4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = hg4Var.e(hg4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = hg4Var.e(hg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = d5f.b(ldf.h(byteBuffer));
            this.f = d5f.b(ldf.h(byteBuffer));
            this.h = ldf.g(byteBuffer);
            this.n = ldf.h(byteBuffer);
        } else {
            this.e = d5f.b(ldf.g(byteBuffer));
            this.f = d5f.b(ldf.g(byteBuffer));
            this.h = ldf.g(byteBuffer);
            this.n = ldf.g(byteBuffer);
        }
        this.r = ldf.d(byteBuffer);
        this.s = ldf.e(byteBuffer);
        ldf.f(byteBuffer);
        ldf.g(byteBuffer);
        ldf.g(byteBuffer);
        this.w = zy6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = ldf.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(d5f.a(date));
            byteBuffer.putLong(d5f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) d5f.a(date));
            byteBuffer.putInt((int) d5f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        odf.b(byteBuffer, this.r);
        odf.c(byteBuffer, this.s);
        odf.d(0, byteBuffer);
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
        qqa b = hg4.b(T, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        bs1.q(hg4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        bs1.q(hg4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        bs1.q(hg4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        bs1.q(hg4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        bs1.q(hg4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        bs1.q(hg4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        bs1.q(hg4.b(S, this, this));
        return jz6.q(sb, this.x, "]");
    }
}
