package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class tmc extends g2 {
    public static final up4 I;
    public static final up4 J;
    public static final up4 K;
    public static final up4 L;
    public static final up4 M;
    public static final up4 N;
    public static final up4 O;
    public static final up4 P;
    public static final up4 Q;
    public static final up4 R;
    public static final up4 S;
    public static final up4 T;
    public static final up4 U;
    public static final up4 V;
    public static final up4 W;
    public static final up4 X;
    public static final up4 Y;
    public static final up4 Z;
    public static final up4 a0;
    public static final up4 b0;
    public static final up4 c0;
    public static final up4 d0;
    public static final up4 e0;
    public static final up4 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public oz6 x;
    public double y;

    static {
        jg4 jg4Var = new jg4(tmc.class, "TrackHeaderBox.java");
        I = jg4Var.e(jg4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = jg4Var.e(jg4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = jg4Var.e(jg4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = jg4Var.e(jg4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = jg4Var.e(jg4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = jg4Var.e(jg4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = jg4Var.e(jg4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = jg4Var.e(jg4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = jg4Var.e(jg4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = jg4Var.e(jg4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = jg4Var.e(jg4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = jg4Var.e(jg4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = jg4Var.e(jg4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = jg4Var.e(jg4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        jg4Var.e(jg4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        jg4Var.e(jg4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        jg4Var.e(jg4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        jg4Var.e(jg4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = jg4Var.e(jg4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = jg4Var.e(jg4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = jg4Var.e(jg4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        jg4Var.e(jg4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = jg4Var.e(jg4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = jg4Var.e(jg4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = jg4Var.e(jg4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = jg4Var.e(jg4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        jg4Var.e(jg4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = jg4Var.e(jg4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = jg4Var.e(jg4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = g6f.b(qef.h(byteBuffer));
            this.f = g6f.b(qef.h(byteBuffer));
            this.h = qef.g(byteBuffer);
            qef.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                jr4.h("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = g6f.b(qef.g(byteBuffer));
            this.f = g6f.b(qef.g(byteBuffer));
            this.h = qef.g(byteBuffer);
            qef.g(byteBuffer);
            this.n = qef.g(byteBuffer);
        }
        qef.g(byteBuffer);
        qef.g(byteBuffer);
        this.r = qef.f(byteBuffer);
        this.s = qef.f(byteBuffer);
        this.w = qef.e(byteBuffer);
        qef.f(byteBuffer);
        this.x = oz6.a(byteBuffer);
        this.y = qef.d(byteBuffer);
        this.H = qef.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        qra c = jg4.c(R, this, this, byteBuffer);
        st9.a().getClass();
        st9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(g6f.a(date));
            byteBuffer.putLong(g6f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) g6f.a(date));
            byteBuffer.putInt((int) g6f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        uef.d(this.r, byteBuffer);
        uef.d(this.s, byteBuffer);
        uef.c(byteBuffer, this.w);
        uef.d(0, byteBuffer);
        this.x.b(byteBuffer);
        uef.b(byteBuffer, this.y);
        uef.b(byteBuffer, this.H);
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
        qra b = jg4.b(S, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        ds1.q(jg4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.q(jg4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        ds1.q(jg4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.q(jg4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        ds1.q(jg4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        ds1.q(jg4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        ds1.q(jg4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        ds1.q(jg4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        ds1.q(jg4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
