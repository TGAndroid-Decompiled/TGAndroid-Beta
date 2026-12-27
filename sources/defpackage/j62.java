package defpackage;

import java.io.File;
import java.util.Comparator;
public final class j62 implements Comparator {
    public final byte a;
    public final z62 b;

    public j62(z62 z62Var, byte b) {
        this.a = b;
        this.b = z62Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        z62 z62Var = this.b;
        s62 s62Var = (s62) obj;
        s62 s62Var2 = (s62) obj2;
        switch (b) {
            case 0:
                File file = s62Var.f;
                if (file != null) {
                    if (s62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != s62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !z62Var.t0) {
                        int i = (s62Var.f.lastModified() > s62Var2.f.lastModified() ? 1 : (s62Var.f.lastModified() == s62Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return s62Var.f.getName().compareToIgnoreCase(s62Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (z62Var.t0) {
                    return s62Var.f.getName().compareToIgnoreCase(s62Var2.f.getName());
                }
                int i2 = (s62Var.f.lastModified() > s62Var2.f.lastModified() ? 1 : (s62Var.f.lastModified() == s62Var2.f.lastModified() ? 0 : -1));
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
