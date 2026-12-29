package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class do4 {
    public static pa3 a(sia siaVar, xa8 xa8Var, uy2 uy2Var, vw4 vw4Var) {
        d64 d64Var = d64.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new pa3(new wh4(siaVar, new ma3(uy2Var, (byte) 1), vw4Var), on2.a(new xj1(d64Var, null, (byte) 3)), xa8Var, uy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new pa3(new wh4(siaVar, uh4.c, vw4Var), on2.a(new xj1(d64Var, null, (byte) 3)), xa8Var, uy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && vy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                jz.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    jz.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
