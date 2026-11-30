package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class m4c extends h2 {
    public static final ui4 F;
    public static final ui4 G;
    public static final ui4 H;
    public static final ui4 I;
    public static final ui4 J;
    public static final ui4 K;
    public static final ui4 L;
    public static final ui4 M;
    public static final ui4 N;
    public static final ui4 O;
    public static final ui4 P;
    public static final ui4 Q;
    public static final ui4 R;
    public static final ui4 S;
    public static final ui4 T;
    public static final ui4 U;
    public static final ui4 V;
    public static final ui4 W;
    public static final ui4 X;
    public static final ui4 Y;
    public static final ui4 Z;
    public static final ui4 a0;
    public static final ui4 b0;
    public static final ui4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public tm6 x;
    public double y;

    static {
        d94 d94Var = new d94(m4c.class, "TrackHeaderBox.java");
        F = d94Var.e(d94Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = d94Var.e(d94Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = d94Var.e(d94Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = d94Var.e(d94Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = d94Var.e(d94Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = d94Var.e(d94Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = d94Var.e(d94Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = d94Var.e(d94Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = d94Var.e(d94Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = d94Var.e(d94Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = d94Var.e(d94Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = d94Var.e(d94Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = d94Var.e(d94Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = d94Var.e(d94Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        d94Var.e(d94Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d94Var.e(d94Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d94Var.e(d94Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d94Var.e(d94Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = d94Var.e(d94Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = d94Var.e(d94Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = d94Var.e(d94Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        d94Var.e(d94Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = d94Var.e(d94Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = d94Var.e(d94Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = d94Var.e(d94Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = d94Var.e(d94Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        d94Var.e(d94Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = d94Var.e(d94Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = d94Var.e(d94Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = bke.b(wse.h(byteBuffer));
            this.f = bke.b(wse.h(byteBuffer));
            this.h = wse.g(byteBuffer);
            wse.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                uj4.l("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = bke.b(wse.g(byteBuffer));
            this.f = bke.b(wse.g(byteBuffer));
            this.h = wse.g(byteBuffer);
            wse.g(byteBuffer);
            this.n = wse.g(byteBuffer);
        }
        wse.g(byteBuffer);
        wse.g(byteBuffer);
        this.r = wse.f(byteBuffer);
        this.s = wse.f(byteBuffer);
        this.w = wse.e(byteBuffer);
        wse.f(byteBuffer);
        this.x = tm6.a(byteBuffer);
        this.y = wse.d(byteBuffer);
        this.E = wse.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i1d c = d94.c(O, this, this, byteBuffer);
        je9.a().getClass();
        je9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(bke.a(date));
            byteBuffer.putLong(bke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) bke.a(date));
            byteBuffer.putInt((int) bke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        xse.d(this.r, byteBuffer);
        xse.d(this.s, byteBuffer);
        xse.c(byteBuffer, this.w);
        xse.d(0, byteBuffer);
        this.x.b(byteBuffer);
        xse.b(byteBuffer, this.y);
        xse.b(byteBuffer, this.E);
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
        i1d b = d94.b(P, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        dp1.r(d94.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dp1.r(d94.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        dp1.r(d94.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dp1.r(d94.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        dp1.r(d94.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        dp1.r(d94.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        dp1.r(d94.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        dp1.r(d94.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        dp1.r(d94.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
