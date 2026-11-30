package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class fk4 {
    public static x83 a(fba fbaVar, r29 r29Var, gx2 gx2Var, ps4 ps4Var) {
        g34 g34Var = g34.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new x83(new xd4(fbaVar, new u83(gx2Var, (byte) 1), ps4Var), cm2.a(new ki1(g34Var, null, (byte) 3)), r29Var, gx2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new x83(new xd4(fbaVar, vd4.c, ps4Var), cm2.a(new ki1(g34Var, null, (byte) 3)), r29Var, gx2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && us5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ag.e(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    ag.e(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
