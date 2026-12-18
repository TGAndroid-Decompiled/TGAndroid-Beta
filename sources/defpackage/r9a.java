package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class r9a extends g2 {
    public static final br4 f;
    public static final br4 h;
    public static final br4 n;
    public List e;

    static {
        ff4 ff4Var = new ff4(r9a.class, "SampleToChunkBox.java");
        f = ff4Var.e(ff4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ff4Var.e(ff4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ff4Var.e(ff4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = jhe.a(dcf.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new q9a(dcf.g(byteBuffer), dcf.g(byteBuffer), dcf.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (q9a q9aVar : this.e) {
            byteBuffer.putInt((int) q9aVar.a);
            byteBuffer.putInt((int) q9aVar.b);
            byteBuffer.putInt((int) q9aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        zpa b = ff4.b(n, this, this);
        as9.a().getClass();
        as9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
