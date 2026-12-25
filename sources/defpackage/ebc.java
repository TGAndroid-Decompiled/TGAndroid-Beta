package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class ebc extends g2 {
    public static final sp4 f;
    public static final sp4 h;
    public List e;

    static {
        hg4 hg4Var = new hg4(ebc.class, "TimeToSampleBox.java");
        hg4Var.e(hg4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = hg4Var.e(hg4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = rie.a(ldf.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new dbc(ldf.g(byteBuffer), ldf.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (dbc dbcVar : this.e) {
            byteBuffer.putInt((int) dbcVar.a);
            byteBuffer.putInt((int) dbcVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        qqa b = hg4.b(h, this, this);
        ss9.a().getClass();
        ss9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
