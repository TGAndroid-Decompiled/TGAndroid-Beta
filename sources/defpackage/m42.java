package defpackage;

import java.io.File;
import java.util.Comparator;
public final class m42 implements Comparator {
    public final byte a;
    public final c52 b;

    public m42(c52 c52Var, byte b) {
        this.a = b;
        this.b = c52Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        c52 c52Var = this.b;
        v42 v42Var = (v42) obj;
        v42 v42Var2 = (v42) obj2;
        switch (b) {
            case 0:
                File file = v42Var.f;
                if (file != null) {
                    if (v42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != v42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !c52Var.q0) {
                        int i = (v42Var.f.lastModified() > v42Var2.f.lastModified() ? 1 : (v42Var.f.lastModified() == v42Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return v42Var.f.getName().compareToIgnoreCase(v42Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (c52Var.q0) {
                    return v42Var.f.getName().compareToIgnoreCase(v42Var2.f.getName());
                }
                int i2 = (v42Var.f.lastModified() > v42Var2.f.lastModified() ? 1 : (v42Var.f.lastModified() == v42Var2.f.lastModified() ? 0 : -1));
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
