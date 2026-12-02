package defpackage;

import java.nio.ByteBuffer;
public final class lmb extends h2 {
    public static final gj4 f;
    public static final gj4 h;
    public long[] e;

    static {
        va4 va4Var = new va4(lmb.class, "SyncSampleBox.java");
        va4Var.e(va4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = va4Var.e(va4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = f2e.a(vwe.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = vwe.g(byteBuffer);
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
        d5d b = va4.b(f, this, this);
        kh9.a().getClass();
        kh9.b(b);
        return dn9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
