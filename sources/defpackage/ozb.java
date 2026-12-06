package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class ozb extends h2 {
    public static final xu4 f;
    public static final xu4 h;
    public List e;

    static {
        ya4 ya4Var = new ya4(ozb.class, "TimeToSampleBox.java");
        ya4Var.e(ya4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = ya4Var.e(ya4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = z3e.a(pye.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new nzb(pye.g(byteBuffer), pye.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (nzb nzbVar : this.e) {
            byteBuffer.putInt((int) nzbVar.a);
            byteBuffer.putInt((int) nzbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        z6d b = ya4.b(h, this, this);
        bj9.a().getClass();
        bj9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
