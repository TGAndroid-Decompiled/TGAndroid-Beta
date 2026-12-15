package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class hn4 {
    public static jb3 a(sha shaVar, kx8 kx8Var, oz2 oz2Var, qv4 qv4Var) {
        x54 x54Var = x54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new jb3(new bh4(shaVar, new gb3(oz2Var, (byte) 1), qv4Var), fo2.a(new uj1(x54Var, null, (byte) 3)), kx8Var, oz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new jb3(new bh4(shaVar, zg4.c, qv4Var), fo2.a(new uj1(x54Var, null, (byte) 3)), kx8Var, oz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && dy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
