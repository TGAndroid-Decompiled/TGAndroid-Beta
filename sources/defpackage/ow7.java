package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class ow7 extends vb6 implements u05 {
    public final byte b;
    public final rw7 c;

    public ow7(rw7 rw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = rw7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        rw7 rw7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = rw7Var.e;
                File file = new File(rw7Var.b.getAbsolutePath() + str);
                rw7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = qxa.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                qxa qxaVar = new qxa(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return qxaVar;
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
                String str2 = rw7Var.d;
                File file2 = new File(rw7Var.b.getAbsolutePath() + str2);
                rw7.f(file2);
                return file2;
        }
    }
}
