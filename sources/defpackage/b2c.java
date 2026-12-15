package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class b2c extends h2 {
    public static final xl4 f;
    public static final xl4 h;
    public List e;

    static {
        rb4 rb4Var = new rb4(b2c.class, "TimeToSampleBox.java");
        rb4Var.e(rb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = rb4Var.e(rb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = n6e.a(g1f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new a2c(g1f.g(byteBuffer), g1f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (a2c a2cVar : this.e) {
            byteBuffer.putInt((int) a2cVar.a);
            byteBuffer.putInt((int) a2cVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        zha b = rb4.b(h, this, this);
        bl9.a().getClass();
        bl9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
