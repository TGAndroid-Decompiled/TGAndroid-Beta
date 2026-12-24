package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class s4c extends h2 {
    public static final gm3 f;
    public static final gm3 h;
    public List e;

    static {
        pb4 pb4Var = new pb4(s4c.class, "TimeToSampleBox.java");
        pb4Var.e(pb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = pb4Var.e(pb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = v9e.a(p4f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new r4c(p4f.g(byteBuffer), p4f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (r4c r4cVar : this.e) {
            byteBuffer.putInt((int) r4cVar.a);
            byteBuffer.putInt((int) r4cVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        yja b = pb4.b(h, this, this);
        ym9.a().getClass();
        ym9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
