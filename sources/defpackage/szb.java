package defpackage;

import java.nio.ByteBuffer;
public final class szb extends g2 {
    public static final sp4 f;
    public static final sp4 h;
    public long[] e;

    static {
        hg4 hg4Var = new hg4(szb.class, "SyncSampleBox.java");
        hg4Var.e(hg4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = hg4Var.e(hg4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = rie.a(ldf.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = ldf.g(byteBuffer);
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
        qqa b = hg4.b(f, this, this);
        ss9.a().getClass();
        ss9.b(b);
        return bxb.j(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
