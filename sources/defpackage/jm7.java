package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class jm7 extends d26 implements rt4 {
    public final byte b;
    public final mm7 c;

    public jm7(mm7 mm7Var, byte b) {
        super(0);
        this.b = b;
        this.c = mm7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        mm7 mm7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = mm7Var.e;
                File file = new File(mm7Var.b.getAbsolutePath() + str);
                mm7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = wja.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                wja wjaVar = new wja(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return wjaVar;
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
                String str2 = mm7Var.d;
                File file2 = new File(mm7Var.b.getAbsolutePath() + str2);
                mm7.f(file2);
                return file2;
        }
    }
}
