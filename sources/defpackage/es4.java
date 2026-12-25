package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class es4 {
    public static rd3 a(jqa jqaVar, ef9 ef9Var, t13 t13Var, y05 y05Var) {
        w94 w94Var = w94.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new rd3(new tl4(jqaVar, new od3(t13Var, (byte) 1), y05Var), iq2.a(new ll1(w94Var, null, (byte) 3)), ef9Var, t13Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new rd3(new tl4(jqaVar, rl4.c, y05Var), iq2.a(new ll1(w94Var, null, (byte) 3)), ef9Var, t13Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && n46.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                a00.e(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    a00.e(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
