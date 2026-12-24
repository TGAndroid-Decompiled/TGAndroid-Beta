package defpackage;

import java.nio.ByteBuffer;
public final class ctb extends h2 {
    public static final gm3 f;
    public static final gm3 h;
    public long[] e;

    static {
        pb4 pb4Var = new pb4(ctb.class, "SyncSampleBox.java");
        pb4Var.e(pb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = pb4Var.e(pb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = v9e.a(q4f.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = q4f.g(byteBuffer);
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
        yja b = pb4.b(f, this, this);
        ym9.a().getClass();
        ym9.b(b);
        return nu9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
