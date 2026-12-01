package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class hl4 {
    public static u93 a(pda pdaVar, ac9 ac9Var, by2 by2Var, rt4 rt4Var) {
        g44 g44Var = g44.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new u93(new ze4(pdaVar, new r93(by2Var, (byte) 1), rt4Var), wm2.a(new wi1(g44Var, null, (byte) 3)), ac9Var, by2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new u93(new ze4(pdaVar, xe4.c, rt4Var), wm2.a(new wi1(g44Var, null, (byte) 3)), ac9Var, by2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && vu5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ag.g(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    ag.g(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
