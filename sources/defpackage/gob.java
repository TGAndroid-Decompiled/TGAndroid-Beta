package defpackage;

import java.nio.ByteBuffer;
public final class gob extends h2 {
    public static final xu4 f;
    public static final xu4 h;
    public long[] e;

    static {
        ya4 ya4Var = new ya4(gob.class, "SyncSampleBox.java");
        ya4Var.e(ya4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ya4Var.e(ya4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = z3e.a(pye.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = pye.g(byteBuffer);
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
        z6d b = ya4.b(f, this, this);
        bj9.a().getClass();
        bj9.b(b);
        return to9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
