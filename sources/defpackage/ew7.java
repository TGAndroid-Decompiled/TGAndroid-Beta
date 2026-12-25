package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class ew7 extends ac6 implements y05 {
    public final byte b;
    public final hw7 c;

    public ew7(hw7 hw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = hw7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        hw7 hw7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = hw7Var.e;
                File file = new File(hw7Var.b.getAbsolutePath() + str);
                hw7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = ywa.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                ywa ywaVar = new ywa(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return ywaVar;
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
                String str2 = hw7Var.d;
                File file2 = new File(hw7Var.b.getAbsolutePath() + str2);
                hw7.f(file2);
                return file2;
        }
    }
}
