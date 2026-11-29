package defpackage;

import java.nio.ByteBuffer;
public final class sv9 extends h2 {
    public static final tk3 n;
    public static final tk3 r;
    public static final tk3 s;
    public static final tk3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        x94 x94Var = new x94(sv9.class, "SampleSizeBox.java");
        n = x94Var.e(x94Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        x94Var.e(x94Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        x94Var.e(x94Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = x94Var.e(x94Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        x94Var.e(x94Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = x94Var.e(x94Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = jte.g(byteBuffer);
        int a = syd.a(jte.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = jte.g(byteBuffer);
            }
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt((int) this.e);
        if (this.e == 0) {
            byteBuffer.putInt(this.f.length);
            long[] jArr = this.f;
            for (long j : jArr) {
                byteBuffer.putInt((int) j);
            }
            return;
        }
        byteBuffer.putInt(this.h);
    }

    @Override
    public final long getContentSize() {
        int i;
        if (this.e == 0) {
            i = this.f.length << 2;
        } else {
            i = 0;
        }
        return i + 12;
    }

    public final String toString() {
        int length;
        t1d b = x94.b(w, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        bq1.r(x94.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        bq1.r(x94.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return ow6.p(sb, length, "]");
    }
}
