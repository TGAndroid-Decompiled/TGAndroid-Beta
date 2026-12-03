package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class my9 extends h2 {
    public static final fj4 f;
    public static final fj4 h;
    public static final fj4 n;
    public List e;

    static {
        ua4 ua4Var = new ua4(my9.class, "SampleToChunkBox.java");
        f = ua4Var.e(ua4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ua4Var.e(ua4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e2e.a(uwe.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new ly9(uwe.g(byteBuffer), uwe.g(byteBuffer), uwe.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (ly9 ly9Var : this.e) {
            byteBuffer.putInt((int) ly9Var.a);
            byteBuffer.putInt((int) ly9Var.b);
            byteBuffer.putInt((int) ly9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        c5d b = ua4.b(n, this, this);
        jh9.a().getClass();
        jh9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
