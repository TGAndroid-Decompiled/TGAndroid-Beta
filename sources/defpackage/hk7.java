package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class hk7 extends c06 implements ps4 {
    public final byte b;
    public final kk7 c;

    public hk7(kk7 kk7Var, byte b) {
        super(0);
        this.b = b;
        this.c = kk7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        kk7 kk7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = kk7Var.e;
                File file = new File(kk7Var.b.getAbsolutePath() + str);
                kk7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = lha.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                lha lhaVar = new lha(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return lhaVar;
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
                String str2 = kk7Var.d;
                File file2 = new File(kk7Var.b.getAbsolutePath() + str2);
                kk7.f(file2);
                return file2;
        }
    }
}
