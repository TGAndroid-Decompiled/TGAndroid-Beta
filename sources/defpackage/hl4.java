package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class hl4 {
    public static u93 a(mda mdaVar, xb9 xb9Var, by2 by2Var, qt4 qt4Var) {
        f44 f44Var = f44.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new u93(new ye4(mdaVar, new r93(by2Var, (byte) 1), qt4Var), wm2.a(new wi1(f44Var, null, (byte) 3)), xb9Var, by2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new u93(new ye4(mdaVar, we4.c, qt4Var), wm2.a(new wi1(f44Var, null, (byte) 3)), xb9Var, by2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && uu5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ag.g(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    ag.g(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
