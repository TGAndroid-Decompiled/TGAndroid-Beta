package defpackage;

import java.io.File;
import java.util.Comparator;
public final class t52 implements Comparator {
    public final byte a;
    public final j62 b;

    public t52(j62 j62Var, byte b) {
        this.a = b;
        this.b = j62Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        j62 j62Var = this.b;
        c62 c62Var = (c62) obj;
        c62 c62Var2 = (c62) obj2;
        switch (b) {
            case 0:
                File file = c62Var.f;
                if (file != null) {
                    if (c62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != c62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !j62Var.t0) {
                        int i = (c62Var.f.lastModified() > c62Var2.f.lastModified() ? 1 : (c62Var.f.lastModified() == c62Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return c62Var.f.getName().compareToIgnoreCase(c62Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (j62Var.t0) {
                    return c62Var.f.getName().compareToIgnoreCase(c62Var2.f.getName());
                }
                int i2 = (c62Var.f.lastModified() > c62Var2.f.lastModified() ? 1 : (c62Var.f.lastModified() == c62Var2.f.lastModified() ? 0 : -1));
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
