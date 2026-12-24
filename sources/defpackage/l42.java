package defpackage;

import java.io.File;
import java.util.Comparator;
public final class l42 implements Comparator {
    public final byte a;
    public final b52 b;

    public l42(b52 b52Var, byte b) {
        this.a = b;
        this.b = b52Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        b52 b52Var = this.b;
        u42 u42Var = (u42) obj;
        u42 u42Var2 = (u42) obj2;
        switch (b) {
            case 0:
                File file = u42Var.f;
                if (file != null) {
                    if (u42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != u42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !b52Var.q0) {
                        int i = (u42Var.f.lastModified() > u42Var2.f.lastModified() ? 1 : (u42Var.f.lastModified() == u42Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return u42Var.f.getName().compareToIgnoreCase(u42Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (b52Var.q0) {
                    return u42Var.f.getName().compareToIgnoreCase(u42Var2.f.getName());
                }
                int i2 = (u42Var.f.lastModified() > u42Var2.f.lastModified() ? 1 : (u42Var.f.lastModified() == u42Var2.f.lastModified() ? 0 : -1));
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
