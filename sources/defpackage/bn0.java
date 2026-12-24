package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.a;
public final class bn0 implements Runnable {
    public final byte a;
    public final Bitmap b;

    public bn0(Bitmap bitmap, byte b) {
        this.a = b;
        this.b = bitmap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Bitmap bitmap = this.b;
        switch (b) {
            case 0:
                try {
                    bitmap.recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "icthumb.jpg"));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                bitmap.recycle();
                return;
        }
    }
}
