package defpackage;

import java.io.File;
public final class dq6 extends File {
    public final byte a;

    public dq6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (g11.a) {
                    ed4.d("delete voice file (trimmed)");
                }
                return super.delete();
            default:
                if (g11.a) {
                    ed4.d("delete voice file (from resume)");
                }
                return super.delete();
        }
    }
}
