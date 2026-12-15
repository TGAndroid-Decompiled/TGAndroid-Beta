package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class ubc extends h2 {
    public static final vl4 F;
    public static final vl4 G;
    public static final vl4 H;
    public static final vl4 I;
    public static final vl4 J;
    public static final vl4 K;
    public static final vl4 L;
    public static final vl4 M;
    public static final vl4 N;
    public static final vl4 O;
    public static final vl4 P;
    public static final vl4 Q;
    public static final vl4 R;
    public static final vl4 S;
    public static final vl4 T;
    public static final vl4 U;
    public static final vl4 V;
    public static final vl4 W;
    public static final vl4 X;
    public static final vl4 Y;
    public static final vl4 Z;
    public static final vl4 a0;
    public static final vl4 b0;
    public static final vl4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public es6 x;
    public double y;

    static {
        pb4 pb4Var = new pb4(ubc.class, "TrackHeaderBox.java");
        F = pb4Var.e(pb4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = pb4Var.e(pb4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = pb4Var.e(pb4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = pb4Var.e(pb4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = pb4Var.e(pb4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = pb4Var.e(pb4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = pb4Var.e(pb4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = pb4Var.e(pb4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = pb4Var.e(pb4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = pb4Var.e(pb4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = pb4Var.e(pb4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = pb4Var.e(pb4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = pb4Var.e(pb4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = pb4Var.e(pb4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        pb4Var.e(pb4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = pb4Var.e(pb4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = pb4Var.e(pb4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = pb4Var.e(pb4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        pb4Var.e(pb4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = pb4Var.e(pb4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = pb4Var.e(pb4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = pb4Var.e(pb4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = pb4Var.e(pb4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        pb4Var.e(pb4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = pb4Var.e(pb4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = pb4Var.e(pb4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = pse.b(w0f.h(byteBuffer));
            this.f = pse.b(w0f.h(byteBuffer));
            this.h = w0f.g(byteBuffer);
            w0f.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                im4.j("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = pse.b(w0f.g(byteBuffer));
            this.f = pse.b(w0f.g(byteBuffer));
            this.h = w0f.g(byteBuffer);
            w0f.g(byteBuffer);
            this.n = w0f.g(byteBuffer);
        }
        w0f.g(byteBuffer);
        w0f.g(byteBuffer);
        this.r = w0f.f(byteBuffer);
        this.s = w0f.f(byteBuffer);
        this.w = w0f.e(byteBuffer);
        w0f.f(byteBuffer);
        this.x = es6.a(byteBuffer);
        this.y = w0f.d(byteBuffer);
        this.E = w0f.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        wha c = pb4.c(O, this, this, byteBuffer);
        yk9.a().getClass();
        yk9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(pse.a(date));
            byteBuffer.putLong(pse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) pse.a(date));
            byteBuffer.putInt((int) pse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        x0f.d(this.r, byteBuffer);
        x0f.d(this.s, byteBuffer);
        x0f.c(byteBuffer, this.w);
        x0f.d(0, byteBuffer);
        this.x.b(byteBuffer);
        x0f.b(byteBuffer, this.y);
        x0f.b(byteBuffer, this.E);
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
        wha b = pb4.b(P, this, this);
        yk9.a().getClass();
        yk9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        ds1.s(pb4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(pb4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        ds1.s(pb4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(pb4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        ds1.s(pb4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        ds1.s(pb4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        ds1.s(pb4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        ds1.s(pb4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        ds1.s(pb4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
