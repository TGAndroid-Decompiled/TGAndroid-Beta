package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class bo7 extends g2 {
    public static final ae3 M;
    public static final ae3 N;
    public static final ae3 O;
    public static final ae3 P;
    public static final ae3 Q;
    public static final ae3 R;
    public static final ae3 S;
    public static final ae3 T;
    public static final ae3 U;
    public static final ae3 V;
    public static final ae3 W;
    public static final ae3 X;
    public static final ae3 Y;
    public static final ae3 Z;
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
    public is6 w;
    public long x;
    public int y;

    static {
        mc4 mc4Var = new mc4(bo7.class, "MovieHeaderBox.java");
        M = mc4Var.e(mc4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = mc4Var.e(mc4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = mc4Var.e(mc4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = mc4Var.e(mc4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = mc4Var.e(mc4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        mc4Var.e(mc4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        mc4Var.e(mc4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = mc4Var.e(mc4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = mc4Var.e(mc4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        mc4Var.e(mc4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        mc4Var.e(mc4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        mc4Var.e(mc4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = mc4Var.e(mc4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        mc4Var.e(mc4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        mc4Var.e(mc4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        mc4Var.e(mc4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        mc4Var.e(mc4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        mc4Var.e(mc4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        mc4Var.e(mc4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        mc4Var.e(mc4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        mc4Var.e(mc4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        mc4Var.e(mc4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = mc4Var.e(mc4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = mc4Var.e(mc4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = mc4Var.e(mc4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        mc4Var.e(mc4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = mc4Var.e(mc4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = mc4Var.e(mc4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = mgh.b(lph.h(byteBuffer));
            this.f = mgh.b(lph.h(byteBuffer));
            this.h = lph.g(byteBuffer);
            this.n = lph.h(byteBuffer);
        } else {
            this.e = mgh.b(lph.g(byteBuffer));
            this.f = mgh.b(lph.g(byteBuffer));
            this.h = lph.g(byteBuffer);
            this.n = lph.g(byteBuffer);
        }
        this.r = lph.d(byteBuffer);
        this.s = lph.e(byteBuffer);
        lph.f(byteBuffer);
        lph.g(byteBuffer);
        lph.g(byteBuffer);
        this.w = is6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = lph.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(mgh.a(date));
            byteBuffer.putLong(mgh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) mgh.a(date));
            byteBuffer.putInt((int) mgh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        mph.b(byteBuffer, this.r);
        mph.c(byteBuffer, this.s);
        mph.d(0, byteBuffer);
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
        fha b = mc4.b(T, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        mq1.q(mc4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        mq1.q(mc4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        mq1.q(mc4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        mq1.q(mc4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        mq1.q(mc4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        mq1.q(mc4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        mq1.q(mc4.b(S, this, this));
        return ss6.r(sb, this.x, "]");
    }
}
