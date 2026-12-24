package defpackage;

import java.io.File;
import java.util.Comparator;
public final class q62 implements Comparator {
    public final byte a;
    public final g72 b;

    public q62(g72 g72Var, byte b) {
        this.a = b;
        this.b = g72Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        g72 g72Var = this.b;
        z62 z62Var = (z62) obj;
        z62 z62Var2 = (z62) obj2;
        switch (b) {
            case 0:
                File file = z62Var.f;
                if (file != null) {
                    if (z62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != z62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !g72Var.t0) {
                        int i = (z62Var.f.lastModified() > z62Var2.f.lastModified() ? 1 : (z62Var.f.lastModified() == z62Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return z62Var.f.getName().compareToIgnoreCase(z62Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (g72Var.t0) {
                    return z62Var.f.getName().compareToIgnoreCase(z62Var2.f.getName());
                }
                int i2 = (z62Var.f.lastModified() > z62Var2.f.lastModified() ? 1 : (z62Var.f.lastModified() == z62Var2.f.lastModified() ? 0 : -1));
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
