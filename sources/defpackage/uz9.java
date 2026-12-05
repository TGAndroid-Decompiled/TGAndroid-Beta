package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class uz9 extends h2 {
    public static final qj4 f;
    public static final qj4 h;
    public static final qj4 n;
    public List e;

    static {
        ua4 ua4Var = new ua4(uz9.class, "SampleToChunkBox.java");
        f = ua4Var.e(ua4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ua4Var.e(ua4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = u3e.a(lye.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new tz9(lye.g(byteBuffer), lye.g(byteBuffer), lye.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (tz9 tz9Var : this.e) {
            byteBuffer.putInt((int) tz9Var.a);
            byteBuffer.putInt((int) tz9Var.b);
            byteBuffer.putInt((int) tz9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        s6d b = ua4.b(n, this, this);
        qi9.a().getClass();
        qi9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
