package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class f0a extends h2 {
    public static final xu4 f;
    public static final xu4 h;
    public static final xu4 n;
    public List e;

    static {
        ya4 ya4Var = new ya4(f0a.class, "SampleToChunkBox.java");
        f = ya4Var.e(ya4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ya4Var.e(ya4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ya4Var.e(ya4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = z3e.a(pye.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new e0a(pye.g(byteBuffer), pye.g(byteBuffer), pye.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (e0a e0aVar : this.e) {
            byteBuffer.putInt((int) e0aVar.a);
            byteBuffer.putInt((int) e0aVar.b);
            byteBuffer.putInt((int) e0aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        z6d b = ya4.b(n, this, this);
        bj9.a().getClass();
        bj9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
