package defpackage;

import java.nio.ByteBuffer;
public final class n9a extends g2 {
    public static final br4 n;
    public static final br4 r;
    public static final br4 s;
    public static final br4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ff4 ff4Var = new ff4(n9a.class, "SampleSizeBox.java");
        n = ff4Var.e(ff4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ff4Var.e(ff4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ff4Var.e(ff4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ff4Var.e(ff4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ff4Var.e(ff4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ff4Var.e(ff4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = dcf.g(byteBuffer);
        int a = jhe.a(dcf.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = dcf.g(byteBuffer);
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
        zpa b = ff4.b(w, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        fr1.q(ff4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        fr1.q(ff4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return ny6.p(sb, length, "]");
    }
}
