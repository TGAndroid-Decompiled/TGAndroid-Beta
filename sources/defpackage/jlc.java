package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class jlc extends g2 {
    public static final sp4 I;
    public static final sp4 J;
    public static final sp4 K;
    public static final sp4 L;
    public static final sp4 M;
    public static final sp4 N;
    public static final sp4 O;
    public static final sp4 P;
    public static final sp4 Q;
    public static final sp4 R;
    public static final sp4 S;
    public static final sp4 T;
    public static final sp4 U;
    public static final sp4 V;
    public static final sp4 W;
    public static final sp4 X;
    public static final sp4 Y;
    public static final sp4 Z;
    public static final sp4 a0;
    public static final sp4 b0;
    public static final sp4 c0;
    public static final sp4 d0;
    public static final sp4 e0;
    public static final sp4 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public zy6 x;
    public double y;

    static {
        hg4 hg4Var = new hg4(jlc.class, "TrackHeaderBox.java");
        I = hg4Var.e(hg4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = hg4Var.e(hg4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = hg4Var.e(hg4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = hg4Var.e(hg4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = hg4Var.e(hg4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = hg4Var.e(hg4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = hg4Var.e(hg4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = hg4Var.e(hg4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = hg4Var.e(hg4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = hg4Var.e(hg4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = hg4Var.e(hg4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = hg4Var.e(hg4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = hg4Var.e(hg4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = hg4Var.e(hg4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        hg4Var.e(hg4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        hg4Var.e(hg4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        hg4Var.e(hg4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        hg4Var.e(hg4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = hg4Var.e(hg4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = hg4Var.e(hg4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = hg4Var.e(hg4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        hg4Var.e(hg4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = hg4Var.e(hg4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = hg4Var.e(hg4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = hg4Var.e(hg4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = hg4Var.e(hg4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        hg4Var.e(hg4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = hg4Var.e(hg4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = hg4Var.e(hg4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = d5f.b(ldf.h(byteBuffer));
            this.f = d5f.b(ldf.h(byteBuffer));
            this.h = ldf.g(byteBuffer);
            ldf.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                hr4.g("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = d5f.b(ldf.g(byteBuffer));
            this.f = d5f.b(ldf.g(byteBuffer));
            this.h = ldf.g(byteBuffer);
            ldf.g(byteBuffer);
            this.n = ldf.g(byteBuffer);
        }
        ldf.g(byteBuffer);
        ldf.g(byteBuffer);
        this.r = ldf.f(byteBuffer);
        this.s = ldf.f(byteBuffer);
        this.w = ldf.e(byteBuffer);
        ldf.f(byteBuffer);
        this.x = zy6.a(byteBuffer);
        this.y = ldf.d(byteBuffer);
        this.H = ldf.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        qqa c = hg4.c(R, this, this, byteBuffer);
        ss9.a().getClass();
        ss9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(d5f.a(date));
            byteBuffer.putLong(d5f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) d5f.a(date));
            byteBuffer.putInt((int) d5f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        odf.d(this.r, byteBuffer);
        odf.d(this.s, byteBuffer);
        odf.c(byteBuffer, this.w);
        odf.d(0, byteBuffer);
        this.x.b(byteBuffer);
        odf.b(byteBuffer, this.y);
        odf.b(byteBuffer, this.H);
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
        qqa b = hg4.b(S, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        bs1.q(hg4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        bs1.q(hg4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        bs1.q(hg4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        bs1.q(hg4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        bs1.q(hg4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        bs1.q(hg4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        bs1.q(hg4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        bs1.q(hg4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        bs1.q(hg4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
