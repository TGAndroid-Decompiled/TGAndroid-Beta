package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class hac extends h2 {
    public static final so4 F;
    public static final so4 G;
    public static final so4 H;
    public static final so4 I;
    public static final so4 J;
    public static final so4 K;
    public static final so4 L;
    public static final so4 M;
    public static final so4 N;
    public static final so4 O;
    public static final so4 P;
    public static final so4 Q;
    public static final so4 R;
    public static final so4 S;
    public static final so4 T;
    public static final so4 U;
    public static final so4 V;
    public static final so4 W;
    public static final so4 X;
    public static final so4 Y;
    public static final so4 Z;
    public static final so4 a0;
    public static final so4 b0;
    public static final so4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public lr6 x;
    public double y;

    static {
        cb4 cb4Var = new cb4(hac.class, "TrackHeaderBox.java");
        F = cb4Var.e(cb4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = cb4Var.e(cb4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = cb4Var.e(cb4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = cb4Var.e(cb4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = cb4Var.e(cb4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = cb4Var.e(cb4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = cb4Var.e(cb4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = cb4Var.e(cb4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = cb4Var.e(cb4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = cb4Var.e(cb4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = cb4Var.e(cb4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = cb4Var.e(cb4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = cb4Var.e(cb4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = cb4Var.e(cb4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        cb4Var.e(cb4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        cb4Var.e(cb4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        cb4Var.e(cb4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        cb4Var.e(cb4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = cb4Var.e(cb4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = cb4Var.e(cb4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = cb4Var.e(cb4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        cb4Var.e(cb4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = cb4Var.e(cb4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = cb4Var.e(cb4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = cb4Var.e(cb4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = cb4Var.e(cb4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        cb4Var.e(cb4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = cb4Var.e(cb4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = cb4Var.e(cb4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = dre.b(lze.h(byteBuffer));
            this.f = dre.b(lze.h(byteBuffer));
            this.h = lze.g(byteBuffer);
            lze.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                ul4.j("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = dre.b(lze.g(byteBuffer));
            this.f = dre.b(lze.g(byteBuffer));
            this.h = lze.g(byteBuffer);
            lze.g(byteBuffer);
            this.n = lze.g(byteBuffer);
        }
        lze.g(byteBuffer);
        lze.g(byteBuffer);
        this.r = lze.f(byteBuffer);
        this.s = lze.f(byteBuffer);
        this.w = lze.e(byteBuffer);
        lze.f(byteBuffer);
        this.x = lr6.a(byteBuffer);
        this.y = lze.d(byteBuffer);
        this.E = lze.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        uga c = cb4.c(O, this, this, byteBuffer);
        gk9.a().getClass();
        gk9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(dre.a(date));
            byteBuffer.putLong(dre.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) dre.a(date));
            byteBuffer.putInt((int) dre.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        mze.d(this.r, byteBuffer);
        mze.d(this.s, byteBuffer);
        mze.c(byteBuffer, this.w);
        mze.d(0, byteBuffer);
        this.x.b(byteBuffer);
        mze.b(byteBuffer, this.y);
        mze.b(byteBuffer, this.E);
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 36;
        } else {
            j = 24;
        }
        return j + 60;
    }

    public final String toString() {
        uga b = cb4.b(P, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        nq1.s(cb4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        nq1.s(cb4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        nq1.s(cb4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        nq1.s(cb4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        nq1.s(cb4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        nq1.s(cb4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        nq1.s(cb4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        nq1.s(cb4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        nq1.s(cb4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
