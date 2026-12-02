package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class nw6 extends h2 {
    public static final gj4 E;
    public static final gj4 F;
    public static final gj4 G;
    public static final gj4 H;
    public static final gj4 I;
    public static final gj4 J;
    public static final gj4 s;
    public static final gj4 w;
    public static final gj4 x;
    public static final gj4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        va4 va4Var = new va4(nw6.class, "MediaHeaderBox.java");
        s = va4Var.e(va4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = va4Var.e(va4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = va4Var.e(va4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = va4Var.e(va4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = va4Var.e(va4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = va4Var.e(va4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        va4Var.e(va4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = va4Var.e(va4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = va4Var.e(va4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = va4Var.e(va4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qoe.b(vwe.h(byteBuffer));
            this.f = qoe.b(vwe.h(byteBuffer));
            this.h = vwe.g(byteBuffer);
            this.n = vwe.h(byteBuffer);
        } else {
            this.e = qoe.b(vwe.g(byteBuffer));
            this.f = qoe.b(vwe.g(byteBuffer));
            this.h = vwe.g(byteBuffer);
            this.n = vwe.g(byteBuffer);
        }
        int f = vwe.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        vwe.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qoe.a(date));
            byteBuffer.putLong(qoe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qoe.a(date));
            byteBuffer.putInt((int) qoe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            xwe.d(i, byteBuffer);
            xwe.d(0, byteBuffer);
            return;
        }
        of6.i(jg4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        d5d b = va4.b(J, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        cq1.r(va4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.r(va4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        cq1.r(va4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.r(va4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        cq1.r(va4.b(E, this, this));
        return z00.k(sb, this.r, "]");
    }
}
