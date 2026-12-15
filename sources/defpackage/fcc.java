package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class fcc extends h2 {
    public static final yl4 F;
    public static final yl4 G;
    public static final yl4 H;
    public static final yl4 I;
    public static final yl4 J;
    public static final yl4 K;
    public static final yl4 L;
    public static final yl4 M;
    public static final yl4 N;
    public static final yl4 O;
    public static final yl4 P;
    public static final yl4 Q;
    public static final yl4 R;
    public static final yl4 S;
    public static final yl4 T;
    public static final yl4 U;
    public static final yl4 V;
    public static final yl4 W;
    public static final yl4 X;
    public static final yl4 Y;
    public static final yl4 Z;
    public static final yl4 a0;
    public static final yl4 b0;
    public static final yl4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public js6 x;
    public double y;

    static {
        sb4 sb4Var = new sb4(fcc.class, "TrackHeaderBox.java");
        F = sb4Var.e(sb4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = sb4Var.e(sb4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = sb4Var.e(sb4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = sb4Var.e(sb4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = sb4Var.e(sb4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = sb4Var.e(sb4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = sb4Var.e(sb4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = sb4Var.e(sb4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = sb4Var.e(sb4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = sb4Var.e(sb4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = sb4Var.e(sb4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = sb4Var.e(sb4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = sb4Var.e(sb4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = sb4Var.e(sb4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        sb4Var.e(sb4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        sb4Var.e(sb4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        sb4Var.e(sb4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        sb4Var.e(sb4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = sb4Var.e(sb4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = sb4Var.e(sb4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = sb4Var.e(sb4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        sb4Var.e(sb4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = sb4Var.e(sb4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = sb4Var.e(sb4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = sb4Var.e(sb4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = sb4Var.e(sb4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        sb4Var.e(sb4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = sb4Var.e(sb4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = sb4Var.e(sb4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = dte.b(k1f.h(byteBuffer));
            this.f = dte.b(k1f.h(byteBuffer));
            this.h = k1f.g(byteBuffer);
            k1f.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                lm4.j("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = dte.b(k1f.g(byteBuffer));
            this.f = dte.b(k1f.g(byteBuffer));
            this.h = k1f.g(byteBuffer);
            k1f.g(byteBuffer);
            this.n = k1f.g(byteBuffer);
        }
        k1f.g(byteBuffer);
        k1f.g(byteBuffer);
        this.r = k1f.f(byteBuffer);
        this.s = k1f.f(byteBuffer);
        this.w = k1f.e(byteBuffer);
        k1f.f(byteBuffer);
        this.x = js6.a(byteBuffer);
        this.y = k1f.d(byteBuffer);
        this.E = k1f.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        cia c = sb4.c(O, this, this, byteBuffer);
        el9.a().getClass();
        el9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(dte.a(date));
            byteBuffer.putLong(dte.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) dte.a(date));
            byteBuffer.putInt((int) dte.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        l1f.d(this.r, byteBuffer);
        l1f.d(this.s, byteBuffer);
        l1f.c(byteBuffer, this.w);
        l1f.d(0, byteBuffer);
        this.x.b(byteBuffer);
        l1f.b(byteBuffer, this.y);
        l1f.b(byteBuffer, this.E);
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
        cia b = sb4.b(P, this, this);
        el9.a().getClass();
        el9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        ds1.s(sb4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(sb4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        ds1.s(sb4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(sb4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        ds1.s(sb4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        ds1.s(sb4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        ds1.s(sb4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        ds1.s(sb4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        ds1.s(sb4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
