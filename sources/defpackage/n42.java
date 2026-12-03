package defpackage;

import java.io.File;
import java.util.Comparator;
public final class n42 implements Comparator {
    public final byte a;
    public final d52 b;

    public n42(d52 d52Var, byte b) {
        this.a = b;
        this.b = d52Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        d52 d52Var = this.b;
        w42 w42Var = (w42) obj;
        w42 w42Var2 = (w42) obj2;
        switch (b) {
            case 0:
                File file = w42Var.f;
                if (file != null) {
                    if (w42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != w42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !d52Var.q0) {
                        int i = (w42Var.f.lastModified() > w42Var2.f.lastModified() ? 1 : (w42Var.f.lastModified() == w42Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return w42Var.f.getName().compareToIgnoreCase(w42Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (d52Var.q0) {
                    return w42Var.f.getName().compareToIgnoreCase(w42Var2.f.getName());
                }
                int i2 = (w42Var.f.lastModified() > w42Var2.f.lastModified() ? 1 : (w42Var.f.lastModified() == w42Var2.f.lastModified() ? 0 : -1));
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
