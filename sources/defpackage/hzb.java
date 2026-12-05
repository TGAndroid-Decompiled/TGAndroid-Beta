package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class hzb extends h2 {
    public static final qj4 f;
    public static final qj4 h;
    public List e;

    static {
        ua4 ua4Var = new ua4(hzb.class, "TimeToSampleBox.java");
        ua4Var.e(ua4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = ua4Var.e(ua4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = u3e.a(lye.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new gzb(lye.g(byteBuffer), lye.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (gzb gzbVar : this.e) {
            byteBuffer.putInt((int) gzbVar.a);
            byteBuffer.putInt((int) gzbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        s6d b = ua4.b(h, this, this);
        qi9.a().getClass();
        qi9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
