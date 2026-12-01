package defpackage;

import java.nio.ByteBuffer;
public final class l5b extends vi2 {
    public static final mi4 h;
    public static final mi4 n;
    public long[] f;

    static {
        ba4 ba4Var = new ba4(l5b.class, "StaticChunkOffsetBox.java");
        h = ba4Var.e(ba4Var.d("getChunkOffsets", "com.coremedia.iso.boxes.StaticChunkOffsetBox", "", "", "[J"));
        n = ba4Var.e(ba4Var.d("setChunkOffsets", "com.coremedia.iso.boxes.StaticChunkOffsetBox", "[J", "chunkOffsets", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e1e.a(wve.g(byteBuffer));
        this.f = new long[a];
        for (int i = 0; i < a; i++) {
            this.f[i] = wve.g(byteBuffer);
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
