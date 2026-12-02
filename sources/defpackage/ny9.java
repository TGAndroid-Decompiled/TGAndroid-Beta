package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class ny9 extends h2 {
    public static final gj4 f;
    public static final gj4 h;
    public static final gj4 n;
    public List e;

    static {
        va4 va4Var = new va4(ny9.class, "SampleToChunkBox.java");
        f = va4Var.e(va4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = va4Var.e(va4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        va4Var.e(va4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = f2e.a(vwe.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new my9(vwe.g(byteBuffer), vwe.g(byteBuffer), vwe.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (my9 my9Var : this.e) {
            byteBuffer.putInt((int) my9Var.a);
            byteBuffer.putInt((int) my9Var.b);
            byteBuffer.putInt((int) my9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        d5d b = va4.b(n, this, this);
        kh9.a().getClass();
        kh9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
