package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class r47 extends g2 {
    public static final br4 H;
    public static final br4 I;
    public static final br4 J;
    public static final br4 K;
    public static final br4 L;
    public static final br4 M;
    public static final br4 s;
    public static final br4 w;
    public static final br4 x;
    public static final br4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        ff4 ff4Var = new ff4(r47.class, "MediaHeaderBox.java");
        s = ff4Var.e(ff4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = ff4Var.e(ff4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = ff4Var.e(ff4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = ff4Var.e(ff4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = ff4Var.e(ff4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = ff4Var.e(ff4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        ff4Var.e(ff4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = ff4Var.e(ff4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = ff4Var.e(ff4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = ff4Var.e(ff4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = t3f.b(dcf.h(byteBuffer));
            this.f = t3f.b(dcf.h(byteBuffer));
            this.h = dcf.g(byteBuffer);
            this.n = dcf.h(byteBuffer);
        } else {
            this.e = t3f.b(dcf.g(byteBuffer));
            this.f = t3f.b(dcf.g(byteBuffer));
            this.h = dcf.g(byteBuffer);
            this.n = dcf.g(byteBuffer);
        }
        int f = dcf.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        dcf.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(t3f.a(date));
            byteBuffer.putLong(t3f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) t3f.a(date));
            byteBuffer.putInt((int) t3f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            hcf.d(i, byteBuffer);
            hcf.d(0, byteBuffer);
            return;
        }
        nn6.k(ny6.m("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        zpa b = ff4.b(M, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        fr1.q(ff4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        fr1.q(ff4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        fr1.q(ff4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        fr1.q(ff4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        fr1.q(ff4.b(H, this, this));
        return y40.k(sb, this.r, "]");
    }
}
