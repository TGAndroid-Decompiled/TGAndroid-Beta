package defpackage;

import java.nio.ByteBuffer;
public final class uqb extends h2 {
    public static final yl4 f;
    public static final yl4 h;
    public long[] e;

    static {
        sb4 sb4Var = new sb4(uqb.class, "SyncSampleBox.java");
        sb4Var.e(sb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = sb4Var.e(sb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = p6e.a(i1f.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = i1f.g(byteBuffer);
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
        aia b = sb4.b(f, this, this);
        cl9.a().getClass();
        cl9.b(b);
        return qs9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
