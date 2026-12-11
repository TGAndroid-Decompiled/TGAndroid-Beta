package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class rm4 {
    public static va3 a(kga kgaVar, tf8 tf8Var, bz2 bz2Var, bv4 bv4Var) {
        h54 h54Var = h54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new va3(new lg4(kgaVar, new sa3(bz2Var, (byte) 1), bv4Var), tn2.a(new rj1(h54Var, null, (byte) 3)), tf8Var, bz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new va3(new lg4(kgaVar, jg4.c, bv4Var), tn2.a(new rj1(h54Var, null, (byte) 3)), tf8Var, bz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && fx5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ug.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    ug.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
