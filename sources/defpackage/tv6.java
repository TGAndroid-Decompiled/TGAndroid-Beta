package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class tv6 extends h2 {
    public static final li4 E;
    public static final li4 F;
    public static final li4 G;
    public static final li4 H;
    public static final li4 I;
    public static final li4 J;
    public static final li4 s;
    public static final li4 w;
    public static final li4 x;
    public static final li4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        aa4 aa4Var = new aa4(tv6.class, "MediaHeaderBox.java");
        s = aa4Var.e(aa4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = aa4Var.e(aa4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = aa4Var.e(aa4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = aa4Var.e(aa4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = aa4Var.e(aa4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = aa4Var.e(aa4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        aa4Var.e(aa4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = aa4Var.e(aa4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = aa4Var.e(aa4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = aa4Var.e(aa4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = rne.b(xve.h(byteBuffer));
            this.f = rne.b(xve.h(byteBuffer));
            this.h = xve.g(byteBuffer);
            this.n = xve.h(byteBuffer);
        } else {
            this.e = rne.b(xve.g(byteBuffer));
            this.f = rne.b(xve.g(byteBuffer));
            this.h = xve.g(byteBuffer);
            this.n = xve.g(byteBuffer);
        }
        int f = xve.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        xve.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(rne.a(date));
            byteBuffer.putLong(rne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) rne.a(date));
            byteBuffer.putInt((int) rne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            zve.d(i, byteBuffer);
            zve.d(0, byteBuffer);
            return;
        }
        te6.i(rw6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        e4d b = aa4.b(J, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        pp1.r(aa4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        pp1.r(aa4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        pp1.r(aa4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        pp1.r(aa4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        pp1.r(aa4.b(E, this, this));
        return m00.k(sb, this.r, "]");
    }
}
