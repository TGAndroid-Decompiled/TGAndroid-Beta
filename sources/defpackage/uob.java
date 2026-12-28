package defpackage;

import java.nio.ByteBuffer;
public final class uob extends g2 {
    public static final ae3 f;
    public static final ae3 h;
    public long[] e;

    static {
        mc4 mc4Var = new mc4(uob.class, "SyncSampleBox.java");
        mc4Var.e(mc4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = mc4Var.e(mc4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = hug.a(lph.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = lph.g(byteBuffer);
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
        fha b = mc4.b(f, this, this);
        hk9.a().getClass();
        hk9.b(b);
        return emb.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
