package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class lk4 {
    public static a93 a(lca lcaVar, eb9 eb9Var, ix2 ix2Var, us4 us4Var) {
        j34 j34Var = j34.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new a93(new de4(lcaVar, new x83(ix2Var, (byte) 1), us4Var), dm2.a(new ki1(j34Var, null, (byte) 3)), eb9Var, ix2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new a93(new de4(lcaVar, be4.c, us4Var), dm2.a(new ki1(j34Var, null, (byte) 3)), eb9Var, ix2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && xt5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                bg.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    bg.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
