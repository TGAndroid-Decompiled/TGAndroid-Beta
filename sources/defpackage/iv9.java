package defpackage;

import java.nio.ByteBuffer;
public final class iv9 extends h2 {
    public static final ui4 n;
    public static final ui4 r;
    public static final ui4 s;
    public static final ui4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        d94 d94Var = new d94(iv9.class, "SampleSizeBox.java");
        n = d94Var.e(d94Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        d94Var.e(d94Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        d94Var.e(d94Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = d94Var.e(d94Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        d94Var.e(d94Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = d94Var.e(d94Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wse.g(byteBuffer);
        int a = zxd.a(wse.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = wse.g(byteBuffer);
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
        i1d b = d94.b(w, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        dp1.r(d94.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        dp1.r(d94.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return uv6.p(sb, length, "]");
    }
}
