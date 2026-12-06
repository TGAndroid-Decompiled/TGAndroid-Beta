package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class n9c extends h2 {
    public static final xu4 F;
    public static final xu4 G;
    public static final xu4 H;
    public static final xu4 I;
    public static final xu4 J;
    public static final xu4 K;
    public static final xu4 L;
    public static final xu4 M;
    public static final xu4 N;
    public static final xu4 O;
    public static final xu4 P;
    public static final xu4 Q;
    public static final xu4 R;
    public static final xu4 S;
    public static final xu4 T;
    public static final xu4 U;
    public static final xu4 V;
    public static final xu4 W;
    public static final xu4 X;
    public static final xu4 Y;
    public static final xu4 Z;
    public static final xu4 a0;
    public static final xu4 b0;
    public static final xu4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public eq6 x;
    public double y;

    static {
        ya4 ya4Var = new ya4(n9c.class, "TrackHeaderBox.java");
        F = ya4Var.e(ya4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = ya4Var.e(ya4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = ya4Var.e(ya4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = ya4Var.e(ya4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = ya4Var.e(ya4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = ya4Var.e(ya4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = ya4Var.e(ya4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = ya4Var.e(ya4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = ya4Var.e(ya4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = ya4Var.e(ya4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = ya4Var.e(ya4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = ya4Var.e(ya4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = ya4Var.e(ya4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = ya4Var.e(ya4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        ya4Var.e(ya4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ya4Var.e(ya4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ya4Var.e(ya4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ya4Var.e(ya4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = ya4Var.e(ya4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = ya4Var.e(ya4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = ya4Var.e(ya4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        ya4Var.e(ya4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = ya4Var.e(ya4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = ya4Var.e(ya4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = ya4Var.e(ya4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = ya4Var.e(ya4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        ya4Var.e(ya4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = ya4Var.e(ya4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = ya4Var.e(ya4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = kqe.b(pye.h(byteBuffer));
            this.f = kqe.b(pye.h(byteBuffer));
            this.h = pye.g(byteBuffer);
            pye.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                ql4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = kqe.b(pye.g(byteBuffer));
            this.f = kqe.b(pye.g(byteBuffer));
            this.h = pye.g(byteBuffer);
            pye.g(byteBuffer);
            this.n = pye.g(byteBuffer);
        }
        pye.g(byteBuffer);
        pye.g(byteBuffer);
        this.r = pye.f(byteBuffer);
        this.s = pye.f(byteBuffer);
        this.w = pye.e(byteBuffer);
        pye.f(byteBuffer);
        this.x = eq6.a(byteBuffer);
        this.y = pye.d(byteBuffer);
        this.E = pye.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        z6d c = ya4.c(O, this, this, byteBuffer);
        bj9.a().getClass();
        bj9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(kqe.a(date));
            byteBuffer.putLong(kqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) kqe.a(date));
            byteBuffer.putInt((int) kqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        rye.d(this.r, byteBuffer);
        rye.d(this.s, byteBuffer);
        rye.c(byteBuffer, this.w);
        rye.d(0, byteBuffer);
        this.x.b(byteBuffer);
        rye.b(byteBuffer, this.y);
        rye.b(byteBuffer, this.E);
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
        z6d b = ya4.b(P, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        iq1.s(ya4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        iq1.s(ya4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        iq1.s(ya4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        iq1.s(ya4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        iq1.s(ya4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        iq1.s(ya4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        iq1.s(ya4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        iq1.s(ya4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        iq1.s(ya4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
