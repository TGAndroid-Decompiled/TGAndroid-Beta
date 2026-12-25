package defpackage;

import java.io.File;
import java.util.Comparator;
public final class o62 implements Comparator {
    public final byte a;
    public final e72 b;

    public o62(e72 e72Var, byte b) {
        this.a = b;
        this.b = e72Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        e72 e72Var = this.b;
        x62 x62Var = (x62) obj;
        x62 x62Var2 = (x62) obj2;
        switch (b) {
            case 0:
                File file = x62Var.f;
                if (file != null) {
                    if (x62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != x62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !e72Var.t0) {
                        int i = (x62Var.f.lastModified() > x62Var2.f.lastModified() ? 1 : (x62Var.f.lastModified() == x62Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return x62Var.f.getName().compareToIgnoreCase(x62Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (e72Var.t0) {
                    return x62Var.f.getName().compareToIgnoreCase(x62Var2.f.getName());
                }
                int i2 = (x62Var.f.lastModified() > x62Var2.f.lastModified() ? 1 : (x62Var.f.lastModified() == x62Var2.f.lastModified() ? 0 : -1));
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
