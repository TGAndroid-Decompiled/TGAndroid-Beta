package defpackage;

import java.io.File;
public final class br6 extends File {
    public final byte a;

    public br6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (r11.a) {
                    ae4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (r11.a) {
                    ae4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
