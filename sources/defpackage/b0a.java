package defpackage;

import java.nio.ByteBuffer;
public final class b0a extends h2 {
    public static final xu4 n;
    public static final xu4 r;
    public static final xu4 s;
    public static final xu4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ya4 ya4Var = new ya4(b0a.class, "SampleSizeBox.java");
        n = ya4Var.e(ya4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ya4Var.e(ya4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ya4Var.e(ya4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ya4Var.e(ya4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ya4Var.e(ya4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ya4Var.e(ya4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = pye.g(byteBuffer);
        int a = z3e.a(pye.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = pye.g(byteBuffer);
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
        z6d b = ya4.b(w, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        iq1.s(ya4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        iq1.s(ya4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return ez6.p(sb, length, "]");
    }
}
