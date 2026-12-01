package defpackage;

import java.nio.ByteBuffer;
public final class olb extends h2 {
    public static final li4 f;
    public static final li4 h;
    public long[] e;

    static {
        aa4 aa4Var = new aa4(olb.class, "SyncSampleBox.java");
        aa4Var.e(aa4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = aa4Var.e(aa4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = b1e.a(tve.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = tve.g(byteBuffer);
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
        a4d b = aa4.b(f, this, this);
        rg9.a().getClass();
        rg9.b(b);
        return jm9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
