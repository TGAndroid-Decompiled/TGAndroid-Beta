package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class sy6 extends h2 {
    public static final vl4 E;
    public static final vl4 F;
    public static final vl4 G;
    public static final vl4 H;
    public static final vl4 I;
    public static final vl4 J;
    public static final vl4 s;
    public static final vl4 w;
    public static final vl4 x;
    public static final vl4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        pb4 pb4Var = new pb4(sy6.class, "MediaHeaderBox.java");
        s = pb4Var.e(pb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = pb4Var.e(pb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = pb4Var.e(pb4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = pb4Var.e(pb4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = pb4Var.e(pb4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = pb4Var.e(pb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        pb4Var.e(pb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = pb4Var.e(pb4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = pb4Var.e(pb4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = pb4Var.e(pb4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = pse.b(w0f.h(byteBuffer));
            this.f = pse.b(w0f.h(byteBuffer));
            this.h = w0f.g(byteBuffer);
            this.n = w0f.h(byteBuffer);
        } else {
            this.e = pse.b(w0f.g(byteBuffer));
            this.f = pse.b(w0f.g(byteBuffer));
            this.h = w0f.g(byteBuffer);
            this.n = w0f.g(byteBuffer);
        }
        int f = w0f.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        w0f.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(pse.a(date));
            byteBuffer.putLong(pse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) pse.a(date));
            byteBuffer.putInt((int) pse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            x0f.d(i, byteBuffer);
            x0f.d(0, byteBuffer);
            return;
        }
        ei6.j(go4.x("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        wha b = pb4.b(J, this, this);
        yk9.a().getClass();
        yk9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        ds1.s(pb4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(pb4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.s(pb4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(pb4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        ds1.s(pb4.b(E, this, this));
        return o40.l(sb, this.r, "]");
    }
}
