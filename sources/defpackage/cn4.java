package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class cn4 {
    public static eb3 a(rja rjaVar, wh8 wh8Var, lz2 lz2Var, yv4 yv4Var) {
        w54 w54Var = w54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new eb3(new zg4(rjaVar, new bb3(lz2Var, (byte) 1), yv4Var), do2.a(new rj1(w54Var, null, (byte) 3)), wh8Var, lz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new eb3(new zg4(rjaVar, xg4.c, yv4Var), do2.a(new rj1(w54Var, null, (byte) 3)), wh8Var, lz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && ry5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
