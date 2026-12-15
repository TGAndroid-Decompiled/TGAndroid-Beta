package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class jp7 extends n56 implements qv4 {
    public final byte b;
    public final mp7 c;

    public jp7(mp7 mp7Var, byte b) {
        super(0);
        this.b = b;
        this.c = mp7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        mp7 mp7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = mp7Var.e;
                File file = new File(mp7Var.b.getAbsolutePath() + str);
                mp7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = hoa.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                hoa hoaVar = new hoa(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return hoaVar;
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
                String str2 = mp7Var.d;
                File file2 = new File(mp7Var.b.getAbsolutePath() + str2);
                mp7.f(file2);
                return file2;
        }
    }
}
