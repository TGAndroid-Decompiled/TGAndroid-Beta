package defpackage;

import java.nio.ByteBuffer;
public final class e6b extends ij2 {
    public static final fj4 h;
    public static final fj4 n;
    public long[] f;

    static {
        ua4 ua4Var = new ua4(e6b.class, "StaticChunkOffsetBox.java");
        h = ua4Var.e(ua4Var.d("getChunkOffsets", "com.coremedia.iso.boxes.StaticChunkOffsetBox", "", "", "[J"));
        n = ua4Var.e(ua4Var.d("setChunkOffsets", "com.coremedia.iso.boxes.StaticChunkOffsetBox", "[J", "chunkOffsets", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e2e.a(uwe.g(byteBuffer));
        this.f = new long[a];
        for (int i = 0; i < a; i++) {
            this.f[i] = uwe.g(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.f.length);
        for (long j : this.f) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.f.length << 2) + 8;
    }
}
