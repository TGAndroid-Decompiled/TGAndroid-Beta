package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class qxb extends h2 {
    public static final fj4 f;
    public static final fj4 h;
    public List e;

    static {
        ua4 ua4Var = new ua4(qxb.class, "TimeToSampleBox.java");
        ua4Var.e(ua4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = ua4Var.e(ua4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e2e.a(uwe.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new pxb(uwe.g(byteBuffer), uwe.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (pxb pxbVar : this.e) {
            byteBuffer.putInt((int) pxbVar.a);
            byteBuffer.putInt((int) pxbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        c5d b = ua4.b(h, this, this);
        jh9.a().getClass();
        jh9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
