package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class o57 extends g2 {
    public static final sp4 H;
    public static final sp4 I;
    public static final sp4 J;
    public static final sp4 K;
    public static final sp4 L;
    public static final sp4 M;
    public static final sp4 s;
    public static final sp4 w;
    public static final sp4 x;
    public static final sp4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        hg4 hg4Var = new hg4(o57.class, "MediaHeaderBox.java");
        s = hg4Var.e(hg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = hg4Var.e(hg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = hg4Var.e(hg4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = hg4Var.e(hg4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = hg4Var.e(hg4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = hg4Var.e(hg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        hg4Var.e(hg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = hg4Var.e(hg4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = hg4Var.e(hg4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = hg4Var.e(hg4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = d5f.b(ldf.h(byteBuffer));
            this.f = d5f.b(ldf.h(byteBuffer));
            this.h = ldf.g(byteBuffer);
            this.n = ldf.h(byteBuffer);
        } else {
            this.e = d5f.b(ldf.g(byteBuffer));
            this.f = d5f.b(ldf.g(byteBuffer));
            this.h = ldf.g(byteBuffer);
            this.n = ldf.g(byteBuffer);
        }
        int f = ldf.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        ldf.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(d5f.a(date));
            byteBuffer.putLong(d5f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) d5f.a(date));
            byteBuffer.putInt((int) d5f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            odf.d(i, byteBuffer);
            odf.d(0, byteBuffer);
            return;
        }
        to6.k(jz6.n("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        qqa b = hg4.b(M, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        bs1.q(hg4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        bs1.q(hg4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        bs1.q(hg4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        bs1.q(hg4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        bs1.q(hg4.b(H, this, this));
        return y50.k(sb, this.r, "]");
    }
}
