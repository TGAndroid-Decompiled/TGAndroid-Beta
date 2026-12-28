package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class vme extends g2 {
    public static final ae3 f;
    public static final ae3 h;
    public List e;

    static {
        mc4 mc4Var = new mc4(vme.class, "TimeToSampleBox.java");
        mc4Var.e(mc4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = mc4Var.e(mc4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = hug.a(lph.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new ume(lph.g(byteBuffer), lph.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (ume umeVar : this.e) {
            byteBuffer.putInt((int) umeVar.a);
            byteBuffer.putInt((int) umeVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        fha b = mc4.b(h, this, this);
        hk9.a().getClass();
        hk9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
