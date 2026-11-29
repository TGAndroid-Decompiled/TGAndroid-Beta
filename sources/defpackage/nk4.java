package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class nk4 {
    public static w93 a(lba lbaVar, ha9 ha9Var, dy2 dy2Var, us4 us4Var) {
        c44 c44Var = c44.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new w93(new ee4(lbaVar, new t93(dy2Var, (byte) 1), us4Var), an2.a(new ij1(c44Var, null, (byte) 3)), ha9Var, dy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new w93(new ee4(lbaVar, ce4.c, us4Var), an2.a(new ij1(c44Var, null, (byte) 3)), ha9Var, dy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && pt5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                bh.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    bh.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
