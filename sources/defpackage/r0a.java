package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class r0a extends h2 {
    public static final fj4 f;
    public static final fj4 h;
    public static final fj4 n;
    public List e;

    static {
        bb4 bb4Var = new bb4(r0a.class, "SampleToChunkBox.java");
        f = bb4Var.e(bb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = bb4Var.e(bb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        bb4Var.e(bb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = l4e.a(cze.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new q0a(cze.g(byteBuffer), cze.g(byteBuffer), cze.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (q0a q0aVar : this.e) {
            byteBuffer.putInt((int) q0aVar.a);
            byteBuffer.putInt((int) q0aVar.b);
            byteBuffer.putInt((int) q0aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        mga b = bb4.b(n, this, this);
        xj9.a().getClass();
        xj9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
