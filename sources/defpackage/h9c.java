package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class h9c extends h2 {
    public static final qj4 F;
    public static final qj4 G;
    public static final qj4 H;
    public static final qj4 I;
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
    public static final qj4 X;
    public static final qj4 Y;
    public static final qj4 Z;
    public static final qj4 a0;
    public static final qj4 b0;
    public static final qj4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public yp6 x;
    public double y;

    static {
        ua4 ua4Var = new ua4(h9c.class, "TrackHeaderBox.java");
        F = ua4Var.e(ua4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = ua4Var.e(ua4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = ua4Var.e(ua4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = ua4Var.e(ua4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = ua4Var.e(ua4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = ua4Var.e(ua4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = ua4Var.e(ua4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = ua4Var.e(ua4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = ua4Var.e(ua4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = ua4Var.e(ua4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = ua4Var.e(ua4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = ua4Var.e(ua4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = ua4Var.e(ua4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = ua4Var.e(ua4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        ua4Var.e(ua4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ua4Var.e(ua4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ua4Var.e(ua4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ua4Var.e(ua4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = ua4Var.e(ua4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = ua4Var.e(ua4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = ua4Var.e(ua4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        ua4Var.e(ua4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = ua4Var.e(ua4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = ua4Var.e(ua4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = ua4Var.e(ua4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = ua4Var.e(ua4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        ua4Var.e(ua4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = ua4Var.e(ua4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = ua4Var.e(ua4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = fqe.b(lye.h(byteBuffer));
            this.f = fqe.b(lye.h(byteBuffer));
            this.h = lye.g(byteBuffer);
            lye.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                ol4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = fqe.b(lye.g(byteBuffer));
            this.f = fqe.b(lye.g(byteBuffer));
            this.h = lye.g(byteBuffer);
            lye.g(byteBuffer);
            this.n = lye.g(byteBuffer);
        }
        lye.g(byteBuffer);
        lye.g(byteBuffer);
        this.r = lye.f(byteBuffer);
        this.s = lye.f(byteBuffer);
        this.w = lye.e(byteBuffer);
        lye.f(byteBuffer);
        this.x = yp6.a(byteBuffer);
        this.y = lye.d(byteBuffer);
        this.E = lye.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        s6d c = ua4.c(O, this, this, byteBuffer);
        qi9.a().getClass();
        qi9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(fqe.a(date));
            byteBuffer.putLong(fqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) fqe.a(date));
            byteBuffer.putInt((int) fqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        nye.d(this.r, byteBuffer);
        nye.d(this.s, byteBuffer);
        nye.c(byteBuffer, this.w);
        nye.d(0, byteBuffer);
        this.x.b(byteBuffer);
        nye.b(byteBuffer, this.y);
        nye.b(byteBuffer, this.E);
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
        s6d b = ua4.b(P, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        cq1.s(ua4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.s(ua4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        cq1.s(ua4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.s(ua4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        cq1.s(ua4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        cq1.s(ua4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        cq1.s(ua4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        cq1.s(ua4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        cq1.s(ua4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
