package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class oq7 extends c66 implements yv4 {
    public final byte b;
    public final rq7 c;

    public oq7(rq7 rq7Var, byte b) {
        super(0);
        this.b = b;
        this.c = rq7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        rq7 rq7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = rq7Var.e;
                File file = new File(rq7Var.b.getAbsolutePath() + str);
                rq7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = iqa.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                iqa iqaVar = new iqa(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return iqaVar;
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
                String str2 = rq7Var.d;
                File file2 = new File(rq7Var.b.getAbsolutePath() + str2);
                rq7.f(file2);
                return file2;
        }
    }
}
