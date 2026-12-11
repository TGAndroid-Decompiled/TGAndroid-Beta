package defpackage;

import java.nio.ByteBuffer;
import java.util.LinkedList;
public final class sg4 extends z1 {
    public static final fj4 d;
    public static final fj4 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        bb4 bb4Var = new bb4(sg4.class, "FileTypeBox.java");
        d = bb4Var.e(bb4Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        bb4Var.e(bb4Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        bb4Var.e(bb4Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = bb4Var.e(bb4Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        bb4Var.e(bb4Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        bb4Var.e(bb4Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = cze.b(byteBuffer);
        this.b = cze.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(cze.b(byteBuffer));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(dz5.d(this.a));
        byteBuffer.putInt((int) this.b);
        for (String str : this.c) {
            byteBuffer.put(dz5.d(str));
        }
    }

    @Override
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        kq1.s(bb4.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        kq1.s(bb4.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
