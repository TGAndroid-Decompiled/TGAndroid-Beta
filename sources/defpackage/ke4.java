package defpackage;

import java.nio.ByteBuffer;
import java.util.LinkedList;
public final class ke4 extends z1 {
    public static final yj3 d;
    public static final yj3 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        f94 f94Var = new f94(ke4.class, "FileTypeBox.java");
        d = f94Var.e(f94Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        f94Var.e(f94Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        f94Var.e(f94Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = f94Var.e(f94Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        f94Var.e(f94Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        f94Var.e(f94Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = tue.b(byteBuffer);
        this.b = tue.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(tue.b(byteBuffer));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(tv5.d(this.a));
        byteBuffer.putInt((int) this.b);
        for (String str : this.c) {
            byteBuffer.put(tv5.d(str));
        }
    }

    @Override
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        dp1.r(f94.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        dp1.r(f94.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
