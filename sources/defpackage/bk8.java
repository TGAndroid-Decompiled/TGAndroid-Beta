package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;
public abstract class bk8 {
    public static vq3 a;
    public static final nw4 b = new nw4(25165824, (byte) 2);
    public static final ju4 c = new ju4(16, 0.75f, true, (byte) 2);
    public static final HashMap d = new HashMap();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
