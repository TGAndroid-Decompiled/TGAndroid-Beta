package defpackage;

import java.io.File;
import java.util.Comparator;
public final class v42 implements Comparator {
    public final byte a;
    public final l52 b;

    public v42(l52 l52Var, byte b) {
        this.a = b;
        this.b = l52Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        l52 l52Var = this.b;
        e52 e52Var = (e52) obj;
        e52 e52Var2 = (e52) obj2;
        switch (b) {
            case 0:
                File file = e52Var.f;
                if (file != null) {
                    if (e52Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != e52Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !l52Var.q0) {
                        int i = (e52Var.f.lastModified() > e52Var2.f.lastModified() ? 1 : (e52Var.f.lastModified() == e52Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return e52Var.f.getName().compareToIgnoreCase(e52Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (l52Var.q0) {
                    return e52Var.f.getName().compareToIgnoreCase(e52Var2.f.getName());
                }
                int i2 = (e52Var.f.lastModified() > e52Var2.f.lastModified() ? 1 : (e52Var.f.lastModified() == e52Var2.f.lastModified() ? 0 : -1));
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
