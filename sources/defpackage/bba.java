package defpackage;

import java.nio.ByteBuffer;
public final class bba extends g2 {
    public static final up4 n;
    public static final up4 r;
    public static final up4 s;
    public static final up4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        jg4 jg4Var = new jg4(bba.class, "SampleSizeBox.java");
        n = jg4Var.e(jg4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        jg4Var.e(jg4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        jg4Var.e(jg4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = jg4Var.e(jg4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        jg4Var.e(jg4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = jg4Var.e(jg4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = qef.g(byteBuffer);
        int a = zje.a(qef.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = qef.g(byteBuffer);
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
        qra b = jg4.b(w, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        ds1.q(jg4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        ds1.q(jg4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return yz6.p(sb, length, "]");
    }
}
