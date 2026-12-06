package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class qn7 extends m36 implements yu4 {
    public final byte b;
    public final tn7 c;

    public qn7(tn7 tn7Var, byte b) {
        super(0);
        this.b = b;
        this.c = tn7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        tn7 tn7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = tn7Var.e;
                File file = new File(tn7Var.b.getAbsolutePath() + str);
                tn7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = gma.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                gma gmaVar = new gma(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return gmaVar;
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
                String str2 = tn7Var.d;
                File file2 = new File(tn7Var.b.getAbsolutePath() + str2);
                tn7.f(file2);
                return file2;
        }
    }
}
