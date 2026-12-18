package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class hv7 extends va6 implements vz4 {
    public final byte b;
    public final kv7 c;

    public hv7(kv7 kv7Var, byte b) {
        super(0);
        this.b = b;
        this.c = kv7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = kv7Var.e;
                File file = new File(kv7Var.b.getAbsolutePath() + str);
                kv7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = iwa.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                iwa iwaVar = new iwa(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return iwaVar;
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
                String str2 = kv7Var.d;
                File file2 = new File(kv7Var.b.getAbsolutePath() + str2);
                kv7.f(file2);
                return file2;
        }
    }
}
