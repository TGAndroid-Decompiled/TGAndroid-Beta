package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class ou6 extends h2 {
    public static final tk3 E;
    public static final tk3 F;
    public static final tk3 G;
    public static final tk3 H;
    public static final tk3 I;
    public static final tk3 J;
    public static final tk3 s;
    public static final tk3 w;
    public static final tk3 x;
    public static final tk3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        x94 x94Var = new x94(ou6.class, "MediaHeaderBox.java");
        s = x94Var.e(x94Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = x94Var.e(x94Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = x94Var.e(x94Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = x94Var.e(x94Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = x94Var.e(x94Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = x94Var.e(x94Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        x94Var.e(x94Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = x94Var.e(x94Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = x94Var.e(x94Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = x94Var.e(x94Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = uke.b(jte.h(byteBuffer));
            this.f = uke.b(jte.h(byteBuffer));
            this.h = jte.g(byteBuffer);
            this.n = jte.h(byteBuffer);
        } else {
            this.e = uke.b(jte.g(byteBuffer));
            this.f = uke.b(jte.g(byteBuffer));
            this.h = jte.g(byteBuffer);
            this.n = jte.g(byteBuffer);
        }
        int f = jte.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        jte.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(uke.a(date));
            byteBuffer.putLong(uke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) uke.a(date));
            byteBuffer.putInt((int) uke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            mte.d(i, byteBuffer);
            mte.d(0, byteBuffer);
            return;
        }
        no5.i(te4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        t1d b = x94.b(J, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        bq1.r(x94.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        bq1.r(x94.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        bq1.r(x94.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        bq1.r(x94.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        bq1.r(x94.b(E, this, this));
        return b10.k(sb, this.r, "]");
    }
}
