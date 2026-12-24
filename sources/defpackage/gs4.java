package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class gs4 {
    public static td3 a(jra jraVar, eg9 eg9Var, v13 v13Var, a15 a15Var) {
        y94 y94Var = y94.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new td3(new vl4(jraVar, new qd3(v13Var, (byte) 1), a15Var), kq2.a(new nl1(y94Var, null, (byte) 3)), eg9Var, v13Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new td3(new vl4(jraVar, tl4.c, a15Var), kq2.a(new nl1(y94Var, null, (byte) 3)), eg9Var, v13Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && q46.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                a00.b(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    a00.b(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
