package defpackage;

import java.nio.ByteBuffer;
public final class crb extends g2 {
    public static final be3 f;
    public static final be3 h;
    public long[] e;

    static {
        nc4 nc4Var = new nc4(crb.class, "SyncSampleBox.java");
        nc4Var.e(nc4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = nc4Var.e(nc4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zxg.a(ysh.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = ysh.g(byteBuffer);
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
        zia b = nc4.b(f, this, this);
        zl9.a().getClass();
        zl9.b(b);
        return mob.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
