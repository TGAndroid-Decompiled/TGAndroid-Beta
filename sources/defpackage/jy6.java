package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class jy6 extends h2 {
    public static final so4 E;
    public static final so4 F;
    public static final so4 G;
    public static final so4 H;
    public static final so4 I;
    public static final so4 J;
    public static final so4 s;
    public static final so4 w;
    public static final so4 x;
    public static final so4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        cb4 cb4Var = new cb4(jy6.class, "MediaHeaderBox.java");
        s = cb4Var.e(cb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = cb4Var.e(cb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = cb4Var.e(cb4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = cb4Var.e(cb4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = cb4Var.e(cb4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = cb4Var.e(cb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        cb4Var.e(cb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = cb4Var.e(cb4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = cb4Var.e(cb4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = cb4Var.e(cb4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = dre.b(lze.h(byteBuffer));
            this.f = dre.b(lze.h(byteBuffer));
            this.h = lze.g(byteBuffer);
            this.n = lze.h(byteBuffer);
        } else {
            this.e = dre.b(lze.g(byteBuffer));
            this.f = dre.b(lze.g(byteBuffer));
            this.h = lze.g(byteBuffer);
            this.n = lze.g(byteBuffer);
        }
        int f = lze.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        lze.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(dre.a(date));
            byteBuffer.putLong(dre.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) dre.a(date));
            byteBuffer.putInt((int) dre.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            mze.d(i, byteBuffer);
            mze.d(0, byteBuffer);
            return;
        }
        jh6.j(bh4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        uga b = cb4.b(J, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        nq1.s(cb4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        nq1.s(cb4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        nq1.s(cb4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        nq1.s(cb4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        nq1.s(cb4.b(E, this, this));
        return k10.k(sb, this.r, "]");
    }
}
