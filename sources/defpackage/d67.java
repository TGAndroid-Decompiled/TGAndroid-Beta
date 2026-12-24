package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class d67 extends g2 {
    public static final up4 H;
    public static final up4 I;
    public static final up4 J;
    public static final up4 K;
    public static final up4 L;
    public static final up4 M;
    public static final up4 s;
    public static final up4 w;
    public static final up4 x;
    public static final up4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        jg4 jg4Var = new jg4(d67.class, "MediaHeaderBox.java");
        s = jg4Var.e(jg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = jg4Var.e(jg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = jg4Var.e(jg4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = jg4Var.e(jg4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = jg4Var.e(jg4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = jg4Var.e(jg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        jg4Var.e(jg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = jg4Var.e(jg4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = jg4Var.e(jg4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = jg4Var.e(jg4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = g6f.b(qef.h(byteBuffer));
            this.f = g6f.b(qef.h(byteBuffer));
            this.h = qef.g(byteBuffer);
            this.n = qef.h(byteBuffer);
        } else {
            this.e = g6f.b(qef.g(byteBuffer));
            this.f = g6f.b(qef.g(byteBuffer));
            this.h = qef.g(byteBuffer);
            this.n = qef.g(byteBuffer);
        }
        int f = qef.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        qef.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(g6f.a(date));
            byteBuffer.putLong(g6f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) g6f.a(date));
            byteBuffer.putInt((int) g6f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            uef.d(i, byteBuffer);
            uef.d(0, byteBuffer);
            return;
        }
        wo6.j(yz6.m("\"", str, "\" language string isn't exactly 3 characters long!"));
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 32;
        } else {
            j = 20;
        }
        return j + 4;
    }

    public final String toString() {
        qra b = jg4.b(M, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        ds1.q(jg4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.q(jg4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.q(jg4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.q(jg4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        ds1.q(jg4.b(H, this, this));
        return y50.k(sb, this.r, "]");
    }
}
