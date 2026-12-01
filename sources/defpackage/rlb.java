package defpackage;

import java.nio.ByteBuffer;
public final class rlb extends h2 {
    public static final mi4 f;
    public static final mi4 h;
    public long[] e;

    static {
        ba4 ba4Var = new ba4(rlb.class, "SyncSampleBox.java");
        ba4Var.e(ba4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ba4Var.e(ba4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e1e.a(wve.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = wve.g(byteBuffer);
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
        d4d b = ba4.b(f, this, this);
        ug9.a().getClass();
        ug9.b(b);
        return mm9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
