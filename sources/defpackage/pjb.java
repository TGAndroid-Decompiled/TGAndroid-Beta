package defpackage;

import java.nio.ByteBuffer;
public final class pjb extends h2 {
    public static final tk3 f;
    public static final tk3 h;
    public long[] e;

    static {
        x94 x94Var = new x94(pjb.class, "SyncSampleBox.java");
        x94Var.e(x94Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = x94Var.e(x94Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = syd.a(jte.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = jte.g(byteBuffer);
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
        t1d b = x94.b(f, this, this);
        te9.a().getClass();
        te9.b(b);
        return mk9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
