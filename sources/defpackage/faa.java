package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class faa extends g2 {
    public static final sp4 f;
    public static final sp4 h;
    public static final sp4 n;
    public List e;

    static {
        hg4 hg4Var = new hg4(faa.class, "SampleToChunkBox.java");
        f = hg4Var.e(hg4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = hg4Var.e(hg4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        hg4Var.e(hg4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = rie.a(ldf.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new eaa(ldf.g(byteBuffer), ldf.g(byteBuffer), ldf.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (eaa eaaVar : this.e) {
            byteBuffer.putInt((int) eaaVar.a);
            byteBuffer.putInt((int) eaaVar.b);
            byteBuffer.putInt((int) eaaVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        qqa b = hg4.b(n, this, this);
        ss9.a().getClass();
        ss9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
