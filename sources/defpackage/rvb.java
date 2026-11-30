package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class rvb extends h2 {
    public static final yj3 f;
    public static final yj3 h;
    public List e;

    static {
        f94 f94Var = new f94(rvb.class, "TimeToSampleBox.java");
        f94Var.e(f94Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = f94Var.e(f94Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zzd.a(tue.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new qvb(tue.g(byteBuffer), tue.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (qvb qvbVar : this.e) {
            byteBuffer.putInt((int) qvbVar.a);
            byteBuffer.putInt((int) qvbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        a3d b = f94.b(h, this, this);
        qf9.a().getClass();
        qf9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
