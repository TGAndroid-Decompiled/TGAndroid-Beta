package defpackage;

import java.io.File;
import java.util.Comparator;
public final class j32 implements Comparator {
    public final byte a;
    public final z32 b;

    public j32(z32 z32Var, byte b) {
        this.a = b;
        this.b = z32Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        z32 z32Var = this.b;
        s32 s32Var = (s32) obj;
        s32 s32Var2 = (s32) obj2;
        switch (b) {
            case 0:
                File file = s32Var.f;
                if (file != null) {
                    if (s32Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != s32Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else if (!isDirectory && !z32Var.d0) {
                        int i = (s32Var.f.lastModified() > s32Var2.f.lastModified() ? 1 : (s32Var.f.lastModified() == s32Var2.f.lastModified() ? 0 : -1));
                        if (i == 0) {
                            return 0;
                        }
                        if (i <= 0) {
                            return 1;
                        }
                    } else {
                        return s32Var.f.getName().compareToIgnoreCase(s32Var2.f.getName());
                    }
                }
                return -1;
            default:
                if (z32Var.d0) {
                    return s32Var.f.getName().compareToIgnoreCase(s32Var2.f.getName());
                }
                int i2 = (s32Var.f.lastModified() > s32Var2.f.lastModified() ? 1 : (s32Var.f.lastModified() == s32Var2.f.lastModified() ? 0 : -1));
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
