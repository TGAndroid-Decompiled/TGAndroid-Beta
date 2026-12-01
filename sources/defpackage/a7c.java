package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class a7c extends h2 {
    public static final li4 F;
    public static final li4 G;
    public static final li4 H;
    public static final li4 I;
    public static final li4 J;
    public static final li4 K;
    public static final li4 L;
    public static final li4 M;
    public static final li4 N;
    public static final li4 O;
    public static final li4 P;
    public static final li4 Q;
    public static final li4 R;
    public static final li4 S;
    public static final li4 T;
    public static final li4 U;
    public static final li4 V;
    public static final li4 W;
    public static final li4 X;
    public static final li4 Y;
    public static final li4 Z;
    public static final li4 a0;
    public static final li4 b0;
    public static final li4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public to6 x;
    public double y;

    static {
        aa4 aa4Var = new aa4(a7c.class, "TrackHeaderBox.java");
        F = aa4Var.e(aa4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = aa4Var.e(aa4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = aa4Var.e(aa4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = aa4Var.e(aa4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = aa4Var.e(aa4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = aa4Var.e(aa4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = aa4Var.e(aa4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = aa4Var.e(aa4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = aa4Var.e(aa4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = aa4Var.e(aa4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = aa4Var.e(aa4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = aa4Var.e(aa4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = aa4Var.e(aa4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = aa4Var.e(aa4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        aa4Var.e(aa4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        aa4Var.e(aa4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        aa4Var.e(aa4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        aa4Var.e(aa4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = aa4Var.e(aa4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = aa4Var.e(aa4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = aa4Var.e(aa4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        aa4Var.e(aa4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = aa4Var.e(aa4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = aa4Var.e(aa4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = aa4Var.e(aa4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = aa4Var.e(aa4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        aa4Var.e(aa4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = aa4Var.e(aa4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = aa4Var.e(aa4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = rne.b(xve.h(byteBuffer));
            this.f = rne.b(xve.h(byteBuffer));
            this.h = xve.g(byteBuffer);
            xve.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                kk4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = rne.b(xve.g(byteBuffer));
            this.f = rne.b(xve.g(byteBuffer));
            this.h = xve.g(byteBuffer);
            xve.g(byteBuffer);
            this.n = xve.g(byteBuffer);
        }
        xve.g(byteBuffer);
        xve.g(byteBuffer);
        this.r = xve.f(byteBuffer);
        this.s = xve.f(byteBuffer);
        this.w = xve.e(byteBuffer);
        xve.f(byteBuffer);
        this.x = to6.a(byteBuffer);
        this.y = xve.d(byteBuffer);
        this.E = xve.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        e4d c = aa4.c(O, this, this, byteBuffer);
        ug9.a().getClass();
        ug9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(rne.a(date));
            byteBuffer.putLong(rne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) rne.a(date));
            byteBuffer.putInt((int) rne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        zve.d(this.r, byteBuffer);
        zve.d(this.s, byteBuffer);
        zve.c(byteBuffer, this.w);
        zve.d(0, byteBuffer);
        this.x.b(byteBuffer);
        zve.b(byteBuffer, this.y);
        zve.b(byteBuffer, this.E);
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
        e4d b = aa4.b(P, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        pp1.r(aa4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        pp1.r(aa4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        pp1.r(aa4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        pp1.r(aa4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        pp1.r(aa4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        pp1.r(aa4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        pp1.r(aa4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        pp1.r(aa4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        pp1.r(aa4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
