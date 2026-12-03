package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class mw6 extends h2 {
    public static final fj4 E;
    public static final fj4 F;
    public static final fj4 G;
    public static final fj4 H;
    public static final fj4 I;
    public static final fj4 J;
    public static final fj4 s;
    public static final fj4 w;
    public static final fj4 x;
    public static final fj4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        ua4 ua4Var = new ua4(mw6.class, "MediaHeaderBox.java");
        s = ua4Var.e(ua4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = ua4Var.e(ua4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = ua4Var.e(ua4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = ua4Var.e(ua4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = ua4Var.e(ua4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = ua4Var.e(ua4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        ua4Var.e(ua4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = ua4Var.e(ua4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = ua4Var.e(ua4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = ua4Var.e(ua4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = poe.b(uwe.h(byteBuffer));
            this.f = poe.b(uwe.h(byteBuffer));
            this.h = uwe.g(byteBuffer);
            this.n = uwe.h(byteBuffer);
        } else {
            this.e = poe.b(uwe.g(byteBuffer));
            this.f = poe.b(uwe.g(byteBuffer));
            this.h = uwe.g(byteBuffer);
            this.n = uwe.g(byteBuffer);
        }
        int f = uwe.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        uwe.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(poe.a(date));
            byteBuffer.putLong(poe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) poe.a(date));
            byteBuffer.putInt((int) poe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            wwe.d(i, byteBuffer);
            wwe.d(0, byteBuffer);
            return;
        }
        nf6.i(ig4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        c5d b = ua4.b(J, this, this);
        jh9.a().getClass();
        jh9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        cq1.r(ua4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.r(ua4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        cq1.r(ua4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.r(ua4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        cq1.r(ua4.b(E, this, this));
        return z00.k(sb, this.r, "]");
    }
}
