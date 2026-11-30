package defpackage;

import java.nio.ByteBuffer;
public final class fjb extends h2 {
    public static final ui4 f;
    public static final ui4 h;
    public long[] e;

    static {
        d94 d94Var = new d94(fjb.class, "SyncSampleBox.java");
        d94Var.e(d94Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = d94Var.e(d94Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zxd.a(wse.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = wse.g(byteBuffer);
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
        i1d b = d94.b(f, this, this);
        je9.a().getClass();
        je9.b(b);
        return ck9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
