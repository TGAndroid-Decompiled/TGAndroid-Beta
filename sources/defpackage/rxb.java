package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class rxb extends h2 {
    public static final gj4 f;
    public static final gj4 h;
    public List e;

    static {
        va4 va4Var = new va4(rxb.class, "TimeToSampleBox.java");
        va4Var.e(va4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = va4Var.e(va4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = f2e.a(vwe.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new qxb(vwe.g(byteBuffer), vwe.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (qxb qxbVar : this.e) {
            byteBuffer.putInt((int) qxbVar.a);
            byteBuffer.putInt((int) qxbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        d5d b = va4.b(h, this, this);
        kh9.a().getClass();
        kh9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
