package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class ex6 extends h2 {
    public static final xu4 E;
    public static final xu4 F;
    public static final xu4 G;
    public static final xu4 H;
    public static final xu4 I;
    public static final xu4 J;
    public static final xu4 s;
    public static final xu4 w;
    public static final xu4 x;
    public static final xu4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        ya4 ya4Var = new ya4(ex6.class, "MediaHeaderBox.java");
        s = ya4Var.e(ya4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = ya4Var.e(ya4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = ya4Var.e(ya4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = ya4Var.e(ya4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = ya4Var.e(ya4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = ya4Var.e(ya4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        ya4Var.e(ya4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = ya4Var.e(ya4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = ya4Var.e(ya4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = ya4Var.e(ya4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = kqe.b(pye.h(byteBuffer));
            this.f = kqe.b(pye.h(byteBuffer));
            this.h = pye.g(byteBuffer);
            this.n = pye.h(byteBuffer);
        } else {
            this.e = kqe.b(pye.g(byteBuffer));
            this.f = kqe.b(pye.g(byteBuffer));
            this.h = pye.g(byteBuffer);
            this.n = pye.g(byteBuffer);
        }
        int f = pye.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        pye.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(kqe.a(date));
            byteBuffer.putLong(kqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) kqe.a(date));
            byteBuffer.putInt((int) kqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            rye.d(i, byteBuffer);
            rye.d(0, byteBuffer);
            return;
        }
        eg6.i(xg4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        z6d b = ya4.b(J, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        iq1.s(ya4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        iq1.s(ya4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        iq1.s(ya4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        iq1.s(ya4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        iq1.s(ya4.b(E, this, this));
        return f10.k(sb, this.r, "]");
    }
}
