package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class k8f extends g2 {
    public static final lh3 I;
    public static final lh3 J;
    public static final lh3 K;
    public static final lh3 L;
    public static final lh3 M;
    public static final lh3 N;
    public static final lh3 O;
    public static final lh3 P;
    public static final lh3 Q;
    public static final lh3 R;
    public static final lh3 S;
    public static final lh3 T;
    public static final lh3 U;
    public static final lh3 V;
    public static final lh3 W;
    public static final lh3 X;
    public static final lh3 Y;
    public static final lh3 Z;
    public static final lh3 a0;
    public static final lh3 b0;
    public static final lh3 c0;
    public static final lh3 d0;
    public static final lh3 e0;
    public static final lh3 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public up6 x;
    public double y;

    static {
        ma4 ma4Var = new ma4(k8f.class, "TrackHeaderBox.java");
        I = ma4Var.e(ma4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = ma4Var.e(ma4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = ma4Var.e(ma4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = ma4Var.e(ma4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = ma4Var.e(ma4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = ma4Var.e(ma4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = ma4Var.e(ma4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = ma4Var.e(ma4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = ma4Var.e(ma4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = ma4Var.e(ma4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = ma4Var.e(ma4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = ma4Var.e(ma4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = ma4Var.e(ma4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = ma4Var.e(ma4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        ma4Var.e(ma4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ma4Var.e(ma4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ma4Var.e(ma4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ma4Var.e(ma4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = ma4Var.e(ma4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = ma4Var.e(ma4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = ma4Var.e(ma4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        ma4Var.e(ma4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = ma4Var.e(ma4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = ma4Var.e(ma4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = ma4Var.e(ma4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = ma4Var.e(ma4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        ma4Var.e(ma4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = ma4Var.e(ma4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = ma4Var.e(ma4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = nsh.b(i1i.h(byteBuffer));
            this.f = nsh.b(i1i.h(byteBuffer));
            this.h = i1i.g(byteBuffer);
            i1i.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                tk4.h("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = nsh.b(i1i.g(byteBuffer));
            this.f = nsh.b(i1i.g(byteBuffer));
            this.h = i1i.g(byteBuffer);
            i1i.g(byteBuffer);
            this.n = i1i.g(byteBuffer);
        }
        i1i.g(byteBuffer);
        i1i.g(byteBuffer);
        this.r = i1i.f(byteBuffer);
        this.s = i1i.f(byteBuffer);
        this.w = i1i.e(byteBuffer);
        i1i.f(byteBuffer);
        this.x = up6.a(byteBuffer);
        this.y = i1i.d(byteBuffer);
        this.H = i1i.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        sca c = ma4.c(R, this, this, byteBuffer);
        ng9.a().getClass();
        ng9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(nsh.a(date));
            byteBuffer.putLong(nsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) nsh.a(date));
            byteBuffer.putInt((int) nsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        l1i.d(this.r, byteBuffer);
        l1i.d(this.s, byteBuffer);
        l1i.c(byteBuffer, this.w);
        l1i.d(0, byteBuffer);
        this.x.b(byteBuffer);
        l1i.b(byteBuffer, this.y);
        l1i.b(byteBuffer, this.H);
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
        sca b = ma4.b(S, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        vp1.q(ma4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        vp1.q(ma4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        vp1.q(ma4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        vp1.q(ma4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        vp1.q(ma4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        vp1.q(ma4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        vp1.q(ma4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        vp1.q(ma4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        vp1.q(ma4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
