package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class cm4 {
    public static oa3 a(fea feaVar, gw8 gw8Var, vy2 vy2Var, lu4 lu4Var) {
        b54 b54Var = b54.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new oa3(new vf4(feaVar, new la3(vy2Var, (byte) 1), lu4Var), ln2.a(new kj1(b54Var, null, (byte) 3)), gw8Var, vy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new oa3(new vf4(feaVar, tf4.c, lu4Var), ln2.a(new kj1(b54Var, null, (byte) 3)), gw8Var, vy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && qv5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                jg.f(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    jg.f(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
