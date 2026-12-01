package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class uv6 extends h2 {
    public static final mi4 E;
    public static final mi4 F;
    public static final mi4 G;
    public static final mi4 H;
    public static final mi4 I;
    public static final mi4 J;
    public static final mi4 s;
    public static final mi4 w;
    public static final mi4 x;
    public static final mi4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        ba4 ba4Var = new ba4(uv6.class, "MediaHeaderBox.java");
        s = ba4Var.e(ba4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = ba4Var.e(ba4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = ba4Var.e(ba4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = ba4Var.e(ba4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = ba4Var.e(ba4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = ba4Var.e(ba4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        ba4Var.e(ba4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = ba4Var.e(ba4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = ba4Var.e(ba4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = ba4Var.e(ba4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qne.b(wve.h(byteBuffer));
            this.f = qne.b(wve.h(byteBuffer));
            this.h = wve.g(byteBuffer);
            this.n = wve.h(byteBuffer);
        } else {
            this.e = qne.b(wve.g(byteBuffer));
            this.f = qne.b(wve.g(byteBuffer));
            this.h = wve.g(byteBuffer);
            this.n = wve.g(byteBuffer);
        }
        int f = wve.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        wve.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qne.a(date));
            byteBuffer.putLong(qne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qne.a(date));
            byteBuffer.putInt((int) qne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            yve.d(i, byteBuffer);
            yve.d(0, byteBuffer);
            return;
        }
        ue6.j(sw6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        d4d b = ba4.b(J, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        pp1.r(ba4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        pp1.r(ba4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        pp1.r(ba4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        pp1.r(ba4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        pp1.r(ba4.b(E, this, this));
        return m00.k(sb, this.r, "]");
    }
}
