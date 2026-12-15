package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class d2a extends h2 {
    public static final yl4 f;
    public static final yl4 h;
    public static final yl4 n;
    public List e;

    static {
        sb4 sb4Var = new sb4(d2a.class, "SampleToChunkBox.java");
        f = sb4Var.e(sb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = sb4Var.e(sb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        sb4Var.e(sb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = r6e.a(k1f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new c2a(k1f.g(byteBuffer), k1f.g(byteBuffer), k1f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (c2a c2aVar : this.e) {
            byteBuffer.putInt((int) c2aVar.a);
            byteBuffer.putInt((int) c2aVar.b);
            byteBuffer.putInt((int) c2aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        cia b = sb4.b(n, this, this);
        el9.a().getClass();
        el9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
