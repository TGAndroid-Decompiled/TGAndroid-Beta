package defpackage;

import java.io.File;
import java.util.Comparator;
public final class r42 implements Comparator {
    public final byte a;
    public final h52 b;

    public r42(h52 h52Var, byte b) {
        this.a = b;
        this.b = h52Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        h52 h52Var = this.b;
        a52 a52Var = (a52) obj;
        a52 a52Var2 = (a52) obj2;
        switch (b) {
            case 0:
                File file = a52Var.f;
                if (file != null) {
                    if (a52Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != a52Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !h52Var.q0) {
                        int i = (a52Var.f.lastModified() > a52Var2.f.lastModified() ? 1 : (a52Var.f.lastModified() == a52Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return a52Var.f.getName().compareToIgnoreCase(a52Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (h52Var.q0) {
                    return a52Var.f.getName().compareToIgnoreCase(a52Var2.f.getName());
                }
                int i2 = (a52Var.f.lastModified() > a52Var2.f.lastModified() ? 1 : (a52Var.f.lastModified() == a52Var2.f.lastModified() ? 0 : -1));
                if (i2 == 0) {
                    return 0;
                }
                if (i2 <= 0) {
                    return 1;
                }
                return -1;
        }
    }
}
