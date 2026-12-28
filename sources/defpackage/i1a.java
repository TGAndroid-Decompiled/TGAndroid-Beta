package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class i1a extends g2 {
    public static final ae3 f;
    public static final ae3 h;
    public static final ae3 n;
    public List e;

    static {
        mc4 mc4Var = new mc4(i1a.class, "SampleToChunkBox.java");
        f = mc4Var.e(mc4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = mc4Var.e(mc4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        mc4Var.e(mc4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = hug.a(lph.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new h1a(lph.g(byteBuffer), lph.g(byteBuffer), lph.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (h1a h1aVar : this.e) {
            byteBuffer.putInt((int) h1aVar.a);
            byteBuffer.putInt((int) h1aVar.b);
            byteBuffer.putInt((int) h1aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        fha b = mc4.b(n, this, this);
        hk9.a().getClass();
        hk9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
