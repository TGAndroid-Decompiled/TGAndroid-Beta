package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class gp7 extends l56 implements ov4 {
    public final byte b;
    public final jp7 c;

    public gp7(jp7 jp7Var, byte b) {
        super(0);
        this.b = b;
        this.c = jp7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        jp7 jp7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = jp7Var.e;
                File file = new File(jp7Var.b.getAbsolutePath() + str);
                jp7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = eoa.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                eoa eoaVar = new eoa(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return eoaVar;
                            }
                            throw new IOException("Failed to mmap counter file");
                        }
                        throw new IOException("Failed to truncate counter file");
                    } catch (Throwable th) {
                        th = th;
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = null;
                }
            default:
                String str2 = jp7Var.d;
                File file2 = new File(jp7Var.b.getAbsolutePath() + str2);
                jp7.f(file2);
                return file2;
        }
    }
}
