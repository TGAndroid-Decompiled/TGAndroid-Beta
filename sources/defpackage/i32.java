package defpackage;

import java.io.File;
import java.util.Comparator;
public final class i32 implements Comparator {
    public final byte a;
    public final y32 b;

    public i32(y32 y32Var, byte b) {
        this.a = b;
        this.b = y32Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        y32 y32Var = this.b;
        r32 r32Var = (r32) obj;
        r32 r32Var2 = (r32) obj2;
        switch (b) {
            case 0:
                File file = r32Var.f;
                if (file != null) {
                    if (r32Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != r32Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !y32Var.t0) {
                        int i = (r32Var.f.lastModified() > r32Var2.f.lastModified() ? 1 : (r32Var.f.lastModified() == r32Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return r32Var.f.getName().compareToIgnoreCase(r32Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (y32Var.t0) {
                    return r32Var.f.getName().compareToIgnoreCase(r32Var2.f.getName());
                }
                int i2 = (r32Var.f.lastModified() > r32Var2.f.lastModified() ? 1 : (r32Var.f.lastModified() == r32Var2.f.lastModified() ? 0 : -1));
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
