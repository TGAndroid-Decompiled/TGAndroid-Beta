package defpackage;

import java.nio.ByteBuffer;
public final class rjb extends g2 {
    public static final lh3 f;
    public static final lh3 h;
    public long[] e;

    static {
        ma4 ma4Var = new ma4(rjb.class, "SyncSampleBox.java");
        ma4Var.e(ma4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ma4Var.e(ma4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = j7h.a(i1i.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = i1i.g(byteBuffer);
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
        sca b = ma4.b(f, this, this);
        ng9.a().getClass();
        ng9.b(b);
        return loa.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
