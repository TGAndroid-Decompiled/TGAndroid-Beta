package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class a1a extends h2 {
    public static final so4 f;
    public static final so4 h;
    public static final so4 n;
    public List e;

    static {
        cb4 cb4Var = new cb4(a1a.class, "SampleToChunkBox.java");
        f = cb4Var.e(cb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = cb4Var.e(cb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        cb4Var.e(cb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = s4e.a(lze.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new z0a(lze.g(byteBuffer), lze.g(byteBuffer), lze.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (z0a z0aVar : this.e) {
            byteBuffer.putInt((int) z0aVar.a);
            byteBuffer.putInt((int) z0aVar.b);
            byteBuffer.putInt((int) z0aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        uga b = cb4.b(n, this, this);
        gk9.a().getClass();
        gk9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
