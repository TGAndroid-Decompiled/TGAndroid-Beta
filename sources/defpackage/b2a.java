package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class b2a extends h2 {
    public static final yl4 f;
    public static final yl4 h;
    public static final yl4 n;
    public List e;

    static {
        sb4 sb4Var = new sb4(b2a.class, "SampleToChunkBox.java");
        f = sb4Var.e(sb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = sb4Var.e(sb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        sb4Var.e(sb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = p6e.a(i1f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new a2a(i1f.g(byteBuffer), i1f.g(byteBuffer), i1f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (a2a a2aVar : this.e) {
            byteBuffer.putInt((int) a2aVar.a);
            byteBuffer.putInt((int) a2aVar.b);
            byteBuffer.putInt((int) a2aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        aia b = sb4.b(n, this, this);
        cl9.a().getClass();
        cl9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
