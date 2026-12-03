package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class bm4 {
    public static na3 a(eea eeaVar, fw8 fw8Var, uy2 uy2Var, ju4 ju4Var) {
        a54 a54Var = a54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new na3(new tf4(eeaVar, new ka3(uy2Var, (byte) 1), ju4Var), kn2.a(new jj1(a54Var, null, (byte) 3)), fw8Var, uy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new na3(new tf4(eeaVar, rf4.c, ju4Var), kn2.a(new jj1(a54Var, null, (byte) 3)), fw8Var, uy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && ov5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ig.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    ig.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
