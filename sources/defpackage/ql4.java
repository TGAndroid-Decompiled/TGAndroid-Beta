package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class ql4 {
    public static a93 a(lca lcaVar, fx6 fx6Var, fx2 fx2Var, fu4 fu4Var) {
        f44 f44Var = f44.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new a93(new sf4(lcaVar, new x83(fx2Var, (byte) 1), fu4Var), am2.a(new gj1(f44Var, null, (byte) 3)), fx6Var, fx2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new a93(new sf4(lcaVar, qf4.c, fu4Var), am2.a(new gj1(f44Var, null, (byte) 3)), fx6Var, fx2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && lv5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                fz.c(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    fz.c(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
