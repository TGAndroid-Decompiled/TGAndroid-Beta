package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class twb extends h2 {
    public static final li4 f;
    public static final li4 h;
    public List e;

    static {
        aa4 aa4Var = new aa4(twb.class, "TimeToSampleBox.java");
        aa4Var.e(aa4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = aa4Var.e(aa4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = b1e.a(tve.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new swb(tve.g(byteBuffer), tve.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (swb swbVar : this.e) {
            byteBuffer.putInt((int) swbVar.a);
            byteBuffer.putInt((int) swbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        a4d b = aa4.b(h, this, this);
        rg9.a().getClass();
        rg9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
