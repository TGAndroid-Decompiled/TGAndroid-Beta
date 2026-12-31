package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class dx9 extends g2 {
    public static final lh3 f;
    public static final lh3 h;
    public static final lh3 n;
    public List e;

    static {
        ma4 ma4Var = new ma4(dx9.class, "SampleToChunkBox.java");
        f = ma4Var.e(ma4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ma4Var.e(ma4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ma4Var.e(ma4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = j7h.a(i1i.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new cx9(i1i.g(byteBuffer), i1i.g(byteBuffer), i1i.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (cx9 cx9Var : this.e) {
            byteBuffer.putInt((int) cx9Var.a);
            byteBuffer.putInt((int) cx9Var.b);
            byteBuffer.putInt((int) cx9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        sca b = ma4.b(n, this, this);
        ng9.a().getClass();
        ng9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
