package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class lm4 {
    public static na3 a(mfa mfaVar, e59 e59Var, uy2 uy2Var, tu4 tu4Var) {
        b54 b54Var = b54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new na3(new eg4(mfaVar, new ka3(uy2Var, (byte) 1), tu4Var), kn2.a(new jj1(b54Var, null, (byte) 3)), e59Var, uy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new na3(new eg4(mfaVar, cg4.c, tu4Var), kn2.a(new jj1(b54Var, null, (byte) 3)), e59Var, uy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && yv5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                jg.e(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    jg.e(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
