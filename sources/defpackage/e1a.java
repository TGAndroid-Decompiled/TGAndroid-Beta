package defpackage;

import java.nio.ByteBuffer;
public final class e1a extends g2 {
    public static final ae3 n;
    public static final ae3 r;
    public static final ae3 s;
    public static final ae3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        mc4 mc4Var = new mc4(e1a.class, "SampleSizeBox.java");
        n = mc4Var.e(mc4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        mc4Var.e(mc4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        mc4Var.e(mc4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = mc4Var.e(mc4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        mc4Var.e(mc4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = mc4Var.e(mc4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lph.g(byteBuffer);
        int a = hug.a(lph.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = lph.g(byteBuffer);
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
        fha b = mc4.b(w, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        mq1.q(mc4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        mq1.q(mc4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return ss6.r(sb, length, "]");
    }
}
