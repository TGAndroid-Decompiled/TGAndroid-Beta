package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class t5c extends h2 {
    public static final yj3 F;
    public static final yj3 G;
    public static final yj3 H;
    public static final yj3 I;
    public static final yj3 J;
    public static final yj3 K;
    public static final yj3 L;
    public static final yj3 M;
    public static final yj3 N;
    public static final yj3 O;
    public static final yj3 P;
    public static final yj3 Q;
    public static final yj3 R;
    public static final yj3 S;
    public static final yj3 T;
    public static final yj3 U;
    public static final yj3 V;
    public static final yj3 W;
    public static final yj3 X;
    public static final yj3 Y;
    public static final yj3 Z;
    public static final yj3 a0;
    public static final yj3 b0;
    public static final yj3 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public wn6 x;
    public double y;

    static {
        f94 f94Var = new f94(t5c.class, "TrackHeaderBox.java");
        F = f94Var.e(f94Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = f94Var.e(f94Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = f94Var.e(f94Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = f94Var.e(f94Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = f94Var.e(f94Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = f94Var.e(f94Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = f94Var.e(f94Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = f94Var.e(f94Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = f94Var.e(f94Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = f94Var.e(f94Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = f94Var.e(f94Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = f94Var.e(f94Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = f94Var.e(f94Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = f94Var.e(f94Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        f94Var.e(f94Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        f94Var.e(f94Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        f94Var.e(f94Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        f94Var.e(f94Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = f94Var.e(f94Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = f94Var.e(f94Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = f94Var.e(f94Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        f94Var.e(f94Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = f94Var.e(f94Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = f94Var.e(f94Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = f94Var.e(f94Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = f94Var.e(f94Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        f94Var.e(f94Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = f94Var.e(f94Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = f94Var.e(f94Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = gme.b(tue.h(byteBuffer));
            this.f = gme.b(tue.h(byteBuffer));
            this.h = tue.g(byteBuffer);
            tue.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                oj4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = gme.b(tue.g(byteBuffer));
            this.f = gme.b(tue.g(byteBuffer));
            this.h = tue.g(byteBuffer);
            tue.g(byteBuffer);
            this.n = tue.g(byteBuffer);
        }
        tue.g(byteBuffer);
        tue.g(byteBuffer);
        this.r = tue.f(byteBuffer);
        this.s = tue.f(byteBuffer);
        this.w = tue.e(byteBuffer);
        tue.f(byteBuffer);
        this.x = wn6.a(byteBuffer);
        this.y = tue.d(byteBuffer);
        this.E = tue.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        a3d c = f94.c(O, this, this, byteBuffer);
        qf9.a().getClass();
        qf9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(gme.a(date));
            byteBuffer.putLong(gme.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) gme.a(date));
            byteBuffer.putInt((int) gme.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        uue.d(this.r, byteBuffer);
        uue.d(this.s, byteBuffer);
        uue.c(byteBuffer, this.w);
        uue.d(0, byteBuffer);
        this.x.b(byteBuffer);
        uue.b(byteBuffer, this.y);
        uue.b(byteBuffer, this.E);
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
        a3d b = f94.b(P, this, this);
        qf9.a().getClass();
        qf9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        dp1.r(f94.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dp1.r(f94.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        dp1.r(f94.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dp1.r(f94.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        dp1.r(f94.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        dp1.r(f94.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        dp1.r(f94.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        dp1.r(f94.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        dp1.r(f94.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
