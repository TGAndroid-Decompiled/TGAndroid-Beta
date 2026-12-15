package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class in4 {
    public static jb3 a(vha vhaVar, nx8 nx8Var, oz2 oz2Var, tv4 tv4Var) {
        y54 y54Var = y54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new jb3(new ch4(vhaVar, new gb3(oz2Var, (byte) 1), tv4Var), fo2.a(new uj1(y54Var, null, (byte) 3)), nx8Var, oz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new jb3(new ch4(vhaVar, ah4.c, tv4Var), fo2.a(new uj1(y54Var, null, (byte) 3)), nx8Var, oz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && gy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                vg.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    vg.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
