package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class d0c extends h2 {
    public static final fj4 f;
    public static final fj4 h;
    public List e;

    static {
        bb4 bb4Var = new bb4(d0c.class, "TimeToSampleBox.java");
        bb4Var.e(bb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = bb4Var.e(bb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = l4e.a(cze.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new c0c(cze.g(byteBuffer), cze.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (c0c c0cVar : this.e) {
            byteBuffer.putInt((int) c0cVar.a);
            byteBuffer.putInt((int) c0cVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        mga b = bb4.b(h, this, this);
        xj9.a().getClass();
        xj9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
