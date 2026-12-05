package defpackage;

import java.nio.ByteBuffer;
public final class qz9 extends h2 {
    public static final qj4 n;
    public static final qj4 r;
    public static final qj4 s;
    public static final qj4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ua4 ua4Var = new ua4(qz9.class, "SampleSizeBox.java");
        n = ua4Var.e(ua4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ua4Var.e(ua4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ua4Var.e(ua4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ua4Var.e(ua4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ua4Var.e(ua4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ua4Var.e(ua4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lye.g(byteBuffer);
        int a = u3e.a(lye.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = lye.g(byteBuffer);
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
        s6d b = ua4.b(w, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        cq1.s(ua4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        cq1.s(ua4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return wx6.q(sb, length, "]");
    }
}
