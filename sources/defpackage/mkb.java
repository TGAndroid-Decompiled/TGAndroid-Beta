package defpackage;

import java.nio.ByteBuffer;
public final class mkb extends h2 {
    public static final yj3 f;
    public static final yj3 h;
    public long[] e;

    static {
        f94 f94Var = new f94(mkb.class, "SyncSampleBox.java");
        f94Var.e(f94Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = f94Var.e(f94Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zzd.a(tue.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = tue.g(byteBuffer);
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
        a3d b = f94.b(f, this, this);
        qf9.a().getClass();
        qf9.b(b);
        return jl9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
