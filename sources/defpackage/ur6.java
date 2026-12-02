package defpackage;

import java.io.File;
public final class ur6 extends File {
    public final byte a;

    public ur6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (d21.a) {
                    ve4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (d21.a) {
                    ve4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
