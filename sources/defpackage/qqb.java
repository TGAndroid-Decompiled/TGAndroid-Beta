package defpackage;

import java.nio.ByteBuffer;
public final class qqb extends h2 {
    public static final xl4 f;
    public static final xl4 h;
    public long[] e;

    static {
        rb4 rb4Var = new rb4(qqb.class, "SyncSampleBox.java");
        rb4Var.e(rb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = rb4Var.e(rb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = n6e.a(g1f.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = g1f.g(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.length);
        for (long j : this.e) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.length << 2) + 8;
    }

    public final String toString() {
        zha b = rb4.b(f, this, this);
        bl9.a().getClass();
        bl9.b(b);
        return ps9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
