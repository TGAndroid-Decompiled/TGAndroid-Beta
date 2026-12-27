package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class tvd extends g2 {
    public static final zo4 f;
    public static final zo4 h;
    public List e;

    static {
        cg4 cg4Var = new cg4(tvd.class, "TimeToSampleBox.java");
        cg4Var.e(cg4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = cg4Var.e(cg4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = g3g.a(ayg.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new svd(ayg.g(byteBuffer), ayg.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (svd svdVar : this.e) {
            byteBuffer.putInt((int) svdVar.a);
            byteBuffer.putInt((int) svdVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        t5f b = cg4.b(h, this, this);
        lt9.a().getClass();
        lt9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
