package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class bac extends h2 {
    public static final fj4 F;
    public static final fj4 G;
    public static final fj4 H;
    public static final fj4 I;
    public static final fj4 J;
    public static final fj4 K;
    public static final fj4 L;
    public static final fj4 M;
    public static final fj4 N;
    public static final fj4 O;
    public static final fj4 P;
    public static final fj4 Q;
    public static final fj4 R;
    public static final fj4 S;
    public static final fj4 T;
    public static final fj4 U;
    public static final fj4 V;
    public static final fj4 W;
    public static final fj4 X;
    public static final fj4 Y;
    public static final fj4 Z;
    public static final fj4 a0;
    public static final fj4 b0;
    public static final fj4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public kr6 x;
    public double y;

    static {
        bb4 bb4Var = new bb4(bac.class, "TrackHeaderBox.java");
        F = bb4Var.e(bb4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = bb4Var.e(bb4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = bb4Var.e(bb4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = bb4Var.e(bb4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = bb4Var.e(bb4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = bb4Var.e(bb4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = bb4Var.e(bb4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = bb4Var.e(bb4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = bb4Var.e(bb4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = bb4Var.e(bb4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = bb4Var.e(bb4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = bb4Var.e(bb4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = bb4Var.e(bb4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = bb4Var.e(bb4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        bb4Var.e(bb4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        bb4Var.e(bb4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        bb4Var.e(bb4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        bb4Var.e(bb4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = bb4Var.e(bb4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = bb4Var.e(bb4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = bb4Var.e(bb4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        bb4Var.e(bb4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = bb4Var.e(bb4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = bb4Var.e(bb4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = bb4Var.e(bb4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = bb4Var.e(bb4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        bb4Var.e(bb4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = bb4Var.e(bb4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = bb4Var.e(bb4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = vqe.b(cze.h(byteBuffer));
            this.f = vqe.b(cze.h(byteBuffer));
            this.h = cze.g(byteBuffer);
            cze.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                ul4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = vqe.b(cze.g(byteBuffer));
            this.f = vqe.b(cze.g(byteBuffer));
            this.h = cze.g(byteBuffer);
            cze.g(byteBuffer);
            this.n = cze.g(byteBuffer);
        }
        cze.g(byteBuffer);
        cze.g(byteBuffer);
        this.r = cze.f(byteBuffer);
        this.s = cze.f(byteBuffer);
        this.w = cze.e(byteBuffer);
        cze.f(byteBuffer);
        this.x = kr6.a(byteBuffer);
        this.y = cze.d(byteBuffer);
        this.E = cze.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        mga c = bb4.c(O, this, this, byteBuffer);
        xj9.a().getClass();
        xj9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(vqe.a(date));
            byteBuffer.putLong(vqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) vqe.a(date));
            byteBuffer.putInt((int) vqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        dze.d(this.r, byteBuffer);
        dze.d(this.s, byteBuffer);
        dze.c(byteBuffer, this.w);
        dze.d(0, byteBuffer);
        this.x.b(byteBuffer);
        dze.b(byteBuffer, this.y);
        dze.b(byteBuffer, this.E);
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
        mga b = bb4.b(P, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        kq1.s(bb4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        kq1.s(bb4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        kq1.s(bb4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        kq1.s(bb4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        kq1.s(bb4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        kq1.s(bb4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        kq1.s(bb4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        kq1.s(bb4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        kq1.s(bb4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
