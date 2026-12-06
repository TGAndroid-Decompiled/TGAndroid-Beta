package defpackage;

import java.io.File;
public final class ls6 extends File {
    public final byte a;

    public ls6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (j21.a) {
                    if4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (j21.a) {
                    if4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
