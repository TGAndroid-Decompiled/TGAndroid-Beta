package defpackage;

import java.io.File;
import java.util.Comparator;
public final class f42 implements Comparator {
    public final byte a;
    public final v42 b;

    public f42(v42 v42Var, byte b) {
        this.a = b;
        this.b = v42Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        v42 v42Var = this.b;
        o42 o42Var = (o42) obj;
        o42 o42Var2 = (o42) obj2;
        switch (b) {
            case 0:
                File file = o42Var.f;
                if (file != null) {
                    if (o42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != o42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !v42Var.d0) {
                        int i = (o42Var.f.lastModified() > o42Var2.f.lastModified() ? 1 : (o42Var.f.lastModified() == o42Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return o42Var.f.getName().compareToIgnoreCase(o42Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (v42Var.d0) {
                    return o42Var.f.getName().compareToIgnoreCase(o42Var2.f.getName());
                }
                int i2 = (o42Var.f.lastModified() > o42Var2.f.lastModified() ? 1 : (o42Var.f.lastModified() == o42Var2.f.lastModified() ? 0 : -1));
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
