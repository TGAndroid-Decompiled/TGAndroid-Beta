package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class ut6 extends h2 {
    public static final ui4 E;
    public static final ui4 F;
    public static final ui4 G;
    public static final ui4 H;
    public static final ui4 I;
    public static final ui4 J;
    public static final ui4 s;
    public static final ui4 w;
    public static final ui4 x;
    public static final ui4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        d94 d94Var = new d94(ut6.class, "MediaHeaderBox.java");
        s = d94Var.e(d94Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = d94Var.e(d94Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = d94Var.e(d94Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = d94Var.e(d94Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = d94Var.e(d94Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = d94Var.e(d94Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        d94Var.e(d94Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = d94Var.e(d94Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = d94Var.e(d94Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = d94Var.e(d94Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = bke.b(wse.h(byteBuffer));
            this.f = bke.b(wse.h(byteBuffer));
            this.h = wse.g(byteBuffer);
            this.n = wse.h(byteBuffer);
        } else {
            this.e = bke.b(wse.g(byteBuffer));
            this.f = bke.b(wse.g(byteBuffer));
            this.h = wse.g(byteBuffer);
            this.n = wse.g(byteBuffer);
        }
        int f = wse.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        wse.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(bke.a(date));
            byteBuffer.putLong(bke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) bke.a(date));
            byteBuffer.putInt((int) bke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            xse.d(i, byteBuffer);
            xse.d(0, byteBuffer);
            return;
        }
        kr5.i(me4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        i1d b = d94.b(J, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        dp1.r(d94.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dp1.r(d94.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        dp1.r(d94.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dp1.r(d94.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        dp1.r(d94.b(E, this, this));
        return b00.k(sb, this.r, "]");
    }
}
