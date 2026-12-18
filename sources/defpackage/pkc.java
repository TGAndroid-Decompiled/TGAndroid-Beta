package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class pkc extends g2 {
    public static final br4 I;
    public static final br4 J;
    public static final br4 K;
    public static final br4 L;
    public static final br4 M;
    public static final br4 N;
    public static final br4 O;
    public static final br4 P;
    public static final br4 Q;
    public static final br4 R;
    public static final br4 S;
    public static final br4 T;
    public static final br4 U;
    public static final br4 V;
    public static final br4 W;
    public static final br4 X;
    public static final br4 Y;
    public static final br4 Z;
    public static final br4 a0;
    public static final br4 b0;
    public static final br4 c0;
    public static final br4 d0;
    public static final br4 e0;
    public static final br4 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public dy6 x;
    public double y;

    static {
        ff4 ff4Var = new ff4(pkc.class, "TrackHeaderBox.java");
        I = ff4Var.e(ff4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = ff4Var.e(ff4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = ff4Var.e(ff4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = ff4Var.e(ff4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = ff4Var.e(ff4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = ff4Var.e(ff4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = ff4Var.e(ff4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = ff4Var.e(ff4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = ff4Var.e(ff4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = ff4Var.e(ff4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = ff4Var.e(ff4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = ff4Var.e(ff4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = ff4Var.e(ff4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = ff4Var.e(ff4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        ff4Var.e(ff4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ff4Var.e(ff4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ff4Var.e(ff4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ff4Var.e(ff4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = ff4Var.e(ff4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = ff4Var.e(ff4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = ff4Var.e(ff4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        ff4Var.e(ff4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = ff4Var.e(ff4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = ff4Var.e(ff4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = ff4Var.e(ff4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = ff4Var.e(ff4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        ff4Var.e(ff4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = ff4Var.e(ff4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = ff4Var.e(ff4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = t3f.b(dcf.h(byteBuffer));
            this.f = t3f.b(dcf.h(byteBuffer));
            this.h = dcf.g(byteBuffer);
            dcf.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                cq4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = t3f.b(dcf.g(byteBuffer));
            this.f = t3f.b(dcf.g(byteBuffer));
            this.h = dcf.g(byteBuffer);
            dcf.g(byteBuffer);
            this.n = dcf.g(byteBuffer);
        }
        dcf.g(byteBuffer);
        dcf.g(byteBuffer);
        this.r = dcf.f(byteBuffer);
        this.s = dcf.f(byteBuffer);
        this.w = dcf.e(byteBuffer);
        dcf.f(byteBuffer);
        this.x = dy6.a(byteBuffer);
        this.y = dcf.d(byteBuffer);
        this.H = dcf.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        zpa c = ff4.c(R, this, this, byteBuffer);
        as9.a().getClass();
        as9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(t3f.a(date));
            byteBuffer.putLong(t3f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) t3f.a(date));
            byteBuffer.putInt((int) t3f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        hcf.d(this.r, byteBuffer);
        hcf.d(this.s, byteBuffer);
        hcf.c(byteBuffer, this.w);
        hcf.d(0, byteBuffer);
        this.x.b(byteBuffer);
        hcf.b(byteBuffer, this.y);
        hcf.b(byteBuffer, this.H);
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
        zpa b = ff4.b(S, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        fr1.q(ff4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        fr1.q(ff4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        fr1.q(ff4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        fr1.q(ff4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        fr1.q(ff4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        fr1.q(ff4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        fr1.q(ff4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        fr1.q(ff4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        fr1.q(ff4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
