package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class a2a extends h2 {
    public static final xl4 f;
    public static final xl4 h;
    public static final xl4 n;
    public List e;

    static {
        rb4 rb4Var = new rb4(a2a.class, "SampleToChunkBox.java");
        f = rb4Var.e(rb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = rb4Var.e(rb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        rb4Var.e(rb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = n6e.a(g1f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new z1a(g1f.g(byteBuffer), g1f.g(byteBuffer), g1f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (z1a z1aVar : this.e) {
            byteBuffer.putInt((int) z1aVar.a);
            byteBuffer.putInt((int) z1aVar.b);
            byteBuffer.putInt((int) z1aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        zha b = rb4.b(n, this, this);
        bl9.a().getClass();
        bl9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
