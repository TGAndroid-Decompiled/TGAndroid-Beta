package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class i0c extends h2 {
    public static final so4 f;
    public static final so4 h;
    public List e;

    static {
        cb4 cb4Var = new cb4(i0c.class, "TimeToSampleBox.java");
        cb4Var.e(cb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = cb4Var.e(cb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = s4e.a(lze.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new h0c(lze.g(byteBuffer), lze.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (h0c h0cVar : this.e) {
            byteBuffer.putInt((int) h0cVar.a);
            byteBuffer.putInt((int) h0cVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        uga b = cb4.b(h, this, this);
        gk9.a().getClass();
        gk9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
