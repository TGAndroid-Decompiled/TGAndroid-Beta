package defpackage;

import java.io.File;
public final class up6 extends File {
    public final byte a;

    public up6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (f21.a) {
                    fd4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (f21.a) {
                    fd4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
