package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class t7c extends h2 {
    public static final gj4 F;
    public static final gj4 G;
    public static final gj4 H;
    public static final gj4 I;
    public static final gj4 J;
    public static final gj4 K;
    public static final gj4 L;
    public static final gj4 M;
    public static final gj4 N;
    public static final gj4 O;
    public static final gj4 P;
    public static final gj4 Q;
    public static final gj4 R;
    public static final gj4 S;
    public static final gj4 T;
    public static final gj4 U;
    public static final gj4 V;
    public static final gj4 W;
    public static final gj4 X;
    public static final gj4 Y;
    public static final gj4 Z;
    public static final gj4 a0;
    public static final gj4 b0;
    public static final gj4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public np6 x;
    public double y;

    static {
        va4 va4Var = new va4(t7c.class, "TrackHeaderBox.java");
        F = va4Var.e(va4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = va4Var.e(va4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = va4Var.e(va4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = va4Var.e(va4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = va4Var.e(va4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = va4Var.e(va4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = va4Var.e(va4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = va4Var.e(va4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = va4Var.e(va4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = va4Var.e(va4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = va4Var.e(va4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = va4Var.e(va4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = va4Var.e(va4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = va4Var.e(va4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        va4Var.e(va4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        va4Var.e(va4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        va4Var.e(va4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        va4Var.e(va4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = va4Var.e(va4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = va4Var.e(va4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = va4Var.e(va4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        va4Var.e(va4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = va4Var.e(va4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = va4Var.e(va4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = va4Var.e(va4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = va4Var.e(va4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        va4Var.e(va4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = va4Var.e(va4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = va4Var.e(va4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qoe.b(vwe.h(byteBuffer));
            this.f = qoe.b(vwe.h(byteBuffer));
            this.h = vwe.g(byteBuffer);
            vwe.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                el4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = qoe.b(vwe.g(byteBuffer));
            this.f = qoe.b(vwe.g(byteBuffer));
            this.h = vwe.g(byteBuffer);
            vwe.g(byteBuffer);
            this.n = vwe.g(byteBuffer);
        }
        vwe.g(byteBuffer);
        vwe.g(byteBuffer);
        this.r = vwe.f(byteBuffer);
        this.s = vwe.f(byteBuffer);
        this.w = vwe.e(byteBuffer);
        vwe.f(byteBuffer);
        this.x = np6.a(byteBuffer);
        this.y = vwe.d(byteBuffer);
        this.E = vwe.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        d5d c = va4.c(O, this, this, byteBuffer);
        kh9.a().getClass();
        kh9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qoe.a(date));
            byteBuffer.putLong(qoe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qoe.a(date));
            byteBuffer.putInt((int) qoe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        xwe.d(this.r, byteBuffer);
        xwe.d(this.s, byteBuffer);
        xwe.c(byteBuffer, this.w);
        xwe.d(0, byteBuffer);
        this.x.b(byteBuffer);
        xwe.b(byteBuffer, this.y);
        xwe.b(byteBuffer, this.E);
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
        d5d b = va4.b(P, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        cq1.r(va4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.r(va4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        cq1.r(va4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.r(va4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        cq1.r(va4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        cq1.r(va4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        cq1.r(va4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        cq1.r(va4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        cq1.r(va4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
