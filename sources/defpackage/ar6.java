package defpackage;

import java.io.File;
public final class ar6 extends File {
    public final byte a;

    public ar6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (r11.a) {
                    zd4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (r11.a) {
                    zd4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
