package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class f2c extends h2 {
    public static final yl4 f;
    public static final yl4 h;
    public List e;

    static {
        sb4 sb4Var = new sb4(f2c.class, "TimeToSampleBox.java");
        sb4Var.e(sb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = sb4Var.e(sb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = r6e.a(k1f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new e2c(k1f.g(byteBuffer), k1f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (e2c e2cVar : this.e) {
            byteBuffer.putInt((int) e2cVar.a);
            byteBuffer.putInt((int) e2cVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        cia b = sb4.b(h, this, this);
        el9.a().getClass();
        el9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
