package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class uec extends h2 {
    public static final gm3 F;
    public static final gm3 G;
    public static final gm3 H;
    public static final gm3 I;
    public static final gm3 J;
    public static final gm3 K;
    public static final gm3 L;
    public static final gm3 M;
    public static final gm3 N;
    public static final gm3 O;
    public static final gm3 P;
    public static final gm3 Q;
    public static final gm3 R;
    public static final gm3 S;
    public static final gm3 T;
    public static final gm3 U;
    public static final gm3 V;
    public static final gm3 W;
    public static final gm3 X;
    public static final gm3 Y;
    public static final gm3 Z;
    public static final gm3 a0;
    public static final gm3 b0;
    public static final gm3 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public mt6 x;
    public double y;

    static {
        pb4 pb4Var = new pb4(uec.class, "TrackHeaderBox.java");
        F = pb4Var.e(pb4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = pb4Var.e(pb4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = pb4Var.e(pb4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = pb4Var.e(pb4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = pb4Var.e(pb4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = pb4Var.e(pb4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = pb4Var.e(pb4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = pb4Var.e(pb4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = pb4Var.e(pb4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = pb4Var.e(pb4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = pb4Var.e(pb4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = pb4Var.e(pb4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = pb4Var.e(pb4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = pb4Var.e(pb4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        pb4Var.e(pb4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = pb4Var.e(pb4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = pb4Var.e(pb4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = pb4Var.e(pb4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        pb4Var.e(pb4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = pb4Var.e(pb4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = pb4Var.e(pb4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = pb4Var.e(pb4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = pb4Var.e(pb4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        pb4Var.e(pb4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = pb4Var.e(pb4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = pb4Var.e(pb4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = cwe.b(q4f.h(byteBuffer));
            this.f = cwe.b(q4f.h(byteBuffer));
            this.h = q4f.g(byteBuffer);
            q4f.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                nm4.j("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = cwe.b(q4f.g(byteBuffer));
            this.f = cwe.b(q4f.g(byteBuffer));
            this.h = q4f.g(byteBuffer);
            q4f.g(byteBuffer);
            this.n = q4f.g(byteBuffer);
        }
        q4f.g(byteBuffer);
        q4f.g(byteBuffer);
        this.r = q4f.f(byteBuffer);
        this.s = q4f.f(byteBuffer);
        this.w = q4f.e(byteBuffer);
        q4f.f(byteBuffer);
        this.x = mt6.a(byteBuffer);
        this.y = q4f.d(byteBuffer);
        this.E = q4f.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        yja c = pb4.c(O, this, this, byteBuffer);
        ym9.a().getClass();
        ym9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(cwe.a(date));
            byteBuffer.putLong(cwe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) cwe.a(date));
            byteBuffer.putInt((int) cwe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        s4f.d(this.r, byteBuffer);
        s4f.d(this.s, byteBuffer);
        s4f.c(byteBuffer, this.w);
        s4f.d(0, byteBuffer);
        this.x.b(byteBuffer);
        s4f.b(byteBuffer, this.y);
        s4f.b(byteBuffer, this.E);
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
        yja b = pb4.b(P, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        xr1.s(pb4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        xr1.s(pb4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        xr1.s(pb4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        xr1.s(pb4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        xr1.s(pb4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        xr1.s(pb4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        xr1.s(pb4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        xr1.s(pb4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        xr1.s(pb4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
