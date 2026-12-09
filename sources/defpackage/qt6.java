package defpackage;

import java.io.File;
public final class qt6 extends File {
    public final byte a;

    public qt6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (o21.a) {
                    mf4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (o21.a) {
                    mf4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
