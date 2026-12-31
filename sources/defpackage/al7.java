package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class al7 extends g2 {
    public static final lh3 M;
    public static final lh3 N;
    public static final lh3 O;
    public static final lh3 P;
    public static final lh3 Q;
    public static final lh3 R;
    public static final lh3 S;
    public static final lh3 T;
    public static final lh3 U;
    public static final lh3 V;
    public static final lh3 W;
    public static final lh3 X;
    public static final lh3 Y;
    public static final lh3 Z;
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
    public up6 w;
    public long x;
    public int y;

    static {
        ma4 ma4Var = new ma4(al7.class, "MovieHeaderBox.java");
        M = ma4Var.e(ma4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = ma4Var.e(ma4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = ma4Var.e(ma4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = ma4Var.e(ma4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = ma4Var.e(ma4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        ma4Var.e(ma4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        ma4Var.e(ma4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = ma4Var.e(ma4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = ma4Var.e(ma4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        ma4Var.e(ma4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ma4Var.e(ma4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        ma4Var.e(ma4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = ma4Var.e(ma4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        ma4Var.e(ma4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        ma4Var.e(ma4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ma4Var.e(ma4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        ma4Var.e(ma4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ma4Var.e(ma4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        ma4Var.e(ma4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ma4Var.e(ma4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        ma4Var.e(ma4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ma4Var.e(ma4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = ma4Var.e(ma4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = ma4Var.e(ma4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = ma4Var.e(ma4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        ma4Var.e(ma4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = ma4Var.e(ma4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = ma4Var.e(ma4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = nsh.b(i1i.h(byteBuffer));
            this.f = nsh.b(i1i.h(byteBuffer));
            this.h = i1i.g(byteBuffer);
            this.n = i1i.h(byteBuffer);
        } else {
            this.e = nsh.b(i1i.g(byteBuffer));
            this.f = nsh.b(i1i.g(byteBuffer));
            this.h = i1i.g(byteBuffer);
            this.n = i1i.g(byteBuffer);
        }
        this.r = i1i.d(byteBuffer);
        this.s = i1i.e(byteBuffer);
        i1i.f(byteBuffer);
        i1i.g(byteBuffer);
        i1i.g(byteBuffer);
        this.w = up6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = i1i.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(nsh.a(date));
            byteBuffer.putLong(nsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) nsh.a(date));
            byteBuffer.putInt((int) nsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        l1i.b(byteBuffer, this.r);
        l1i.c(byteBuffer, this.s);
        l1i.d(0, byteBuffer);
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
        sca b = ma4.b(T, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        vp1.q(ma4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        vp1.q(ma4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        vp1.q(ma4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        vp1.q(ma4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        vp1.q(ma4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        vp1.q(ma4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        vp1.q(ma4.b(S, this, this));
        return zo6.r(sb, this.x, "]");
    }
}
