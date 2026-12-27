package defpackage;

import java.nio.ByteBuffer;
public final class s0c extends g2 {
    public static final zo4 f;
    public static final zo4 h;
    public long[] e;

    static {
        cg4 cg4Var = new cg4(s0c.class, "SyncSampleBox.java");
        cg4Var.e(cg4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = cg4Var.e(cg4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = g3g.a(ayg.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = ayg.g(byteBuffer);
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
        t5f b = cg4.b(f, this, this);
        lt9.a().getClass();
        lt9.b(b);
        return ayb.j(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
