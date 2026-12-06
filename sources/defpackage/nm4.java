package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class nm4 {
    public static sa3 a(xfa xfaVar, n59 n59Var, zy2 zy2Var, yu4 yu4Var) {
        f54 f54Var = f54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new sa3(new ig4(xfaVar, new pa3(zy2Var, (byte) 1), yu4Var), on2.a(new pj1(f54Var, null, (byte) 3)), n59Var, zy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new sa3(new ig4(xfaVar, gg4.c, yu4Var), on2.a(new pj1(f54Var, null, (byte) 3)), n59Var, zy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && dw5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                pg.e(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    pg.e(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
