package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class iw6 extends g2 {
    public static final lh3 H;
    public static final lh3 I;
    public static final lh3 J;
    public static final lh3 K;
    public static final lh3 L;
    public static final lh3 M;
    public static final lh3 s;
    public static final lh3 w;
    public static final lh3 x;
    public static final lh3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        ma4 ma4Var = new ma4(iw6.class, "MediaHeaderBox.java");
        s = ma4Var.e(ma4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = ma4Var.e(ma4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = ma4Var.e(ma4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = ma4Var.e(ma4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = ma4Var.e(ma4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = ma4Var.e(ma4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        ma4Var.e(ma4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = ma4Var.e(ma4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = ma4Var.e(ma4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = ma4Var.e(ma4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = nsh.b(i1i.h(byteBuffer));
            this.f = nsh.b(i1i.h(byteBuffer));
            this.h = i1i.g(byteBuffer);
            this.n = i1i.h(byteBuffer);
        } else {
            this.e = nsh.b(i1i.g(byteBuffer));
            this.f = nsh.b(i1i.g(byteBuffer));
            this.h = i1i.g(byteBuffer);
            this.n = i1i.g(byteBuffer);
        }
        int f = i1i.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        i1i.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(nsh.a(date));
            byteBuffer.putLong(nsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) nsh.a(date));
            byteBuffer.putInt((int) nsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            l1i.d(i, byteBuffer);
            l1i.d(0, byteBuffer);
            return;
        }
        qf6.j(zo6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        sca b = ma4.b(M, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        vp1.q(ma4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        vp1.q(ma4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        vp1.q(ma4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        vp1.q(ma4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        vp1.q(ma4.b(H, this, this));
        return c50.k(sb, this.r, "]");
    }
}
