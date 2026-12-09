package defpackage;

import java.nio.ByteBuffer;
public final class cpb extends h2 {
    public static final so4 f;
    public static final so4 h;
    public long[] e;

    static {
        cb4 cb4Var = new cb4(cpb.class, "SyncSampleBox.java");
        cb4Var.e(cb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = cb4Var.e(cb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = s4e.a(lze.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = lze.g(byteBuffer);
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
        uga b = cb4.b(f, this, this);
        gk9.a().getClass();
        gk9.b(b);
        return op9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
