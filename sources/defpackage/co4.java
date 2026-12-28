package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class co4 {
    public static oa3 a(yga ygaVar, f98 f98Var, sy2 sy2Var, uw4 uw4Var) {
        c64 c64Var = c64.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new oa3(new vh4(ygaVar, new la3(sy2Var, (byte) 1), uw4Var), nn2.a(new wj1(c64Var, null, (byte) 3)), f98Var, sy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new oa3(new vh4(ygaVar, th4.c, uw4Var), nn2.a(new wj1(c64Var, null, (byte) 3)), f98Var, sy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && uy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                jz.c(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    jz.c(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
